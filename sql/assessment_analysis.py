import psycopg2

conn_args = {
    'host':'127.0.0.1',
    'port':'5432',
    'database':'sca_repository',
    'user':'sca',
    'password':'sca.25mnb'
    }

REPEATED_IDS_QUERY = """SELECT ids, COUNT(uid_session) AS total
FROM
(
SELECT string_agg(sample_identifier,'#' ORDER BY sample_identifier) as ids, uid_session FROM coffee_sample
GROUP BY uid_session
ORDER BY string_agg(sample_identifier,'#' ORDER BY sample_identifier)
)
GROUP BY ids HAVING COUNT(uid_session) > 1"""

ASSESSMENTS_BY_IDS_QUERY = """
SELECT ap.uid_assessment,ap.uid_session,ap.uid_sample,cs.sample_identifier,
    ap.assessment_date,ap.assessment_type,ap.is_blind, ap.purpose
FROM assessment_physical ap
JOIN coffee_sample cs ON ap.uid_sample = cs.uid_sample
WHERE ap.uid_session IN 
(SELECT uid_session FROM
    (
    SELECT string_agg(sample_identifier,'#' ORDER BY sample_identifier) as ids, uid_session FROM coffee_sample
    GROUP BY uid_session
    ORDER BY string_agg(sample_identifier,'#' ORDER BY sample_identifier)
    )
WHERE ids = %(ids)s)
"""

ASSESSMENTS_IGNORE_COLUMNS = [0,1,2]

#####
# Compares two lists
def are_lists_equal(l1, l2, columns_to_ignore):
    if len(l1) != len(l2):
        return False
    for ii in [k for k in range(0, len(l1)) if k not in columns_to_ignore]:
        if l1[ii] != l2[ii]:
            return False
    return True

#####
# Checks if a lists is equal to an element of a list of lists
def is_list_in(slist, llists, columns_to_ignore):
    for elist in llists:
        if are_lists_equal(slist, elist, columns_to_ignore):
            return True
    return False

#####
# Finds all the lists that are distinct in a list of lists
def find_distinct_lists(llists, columns_to_ignore):
    if len(llists) < 2:
        return llists
    distinct_lists = []
    for slist in llists:
        if not is_list_in(slist, distinct_lists, columns_to_ignore):
            distinct_lists.append(slist)
    return distinct_lists

# MAIN PROGRAM
try:
    pg_connection = psycopg2.connect(**conn_args)
    print(f'DB in {pg_connection.encoding}')
    cursor = pg_connection.cursor()
    cursor.execute(REPEATED_IDS_QUERY)
    counter = 0
    idsets_list = cursor.fetchall()
    for id_set in idsets_list:
        counter += 1
        cursor.execute(ASSESSMENTS_BY_IDS_QUERY,{'ids':id_set[0]})
        aps = cursor.fetchall()
        aps_counter = 0
        aps_by_identifier = {}
        for aphys in aps:
            aps_counter += 1
            if aphys[3] in aps_by_identifier:
                aps_by_identifier[aphys[3]].append(aphys)
            else:
                aps_by_identifier[aphys[3]] = [aphys]
        #print(f'set {id_set[0]} was found in {aps_counter} assessments')
        for identifier, assessments in aps_by_identifier.items():
            distinct_assessments = find_distinct_lists(assessments, ASSESSMENTS_IGNORE_COLUMNS)
            if len(distinct_assessments) > 1:
                print(f'Sample {identifier} has {len(distinct_assessments)} distinct physical assessments: {distinct_assessments}')
    
    print(f'{counter} sets processed')
except (Exception, psycopg2.Error) as error:
    print('Error connecting to DB:', error)