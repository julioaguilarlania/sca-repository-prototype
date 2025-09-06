import psycopg2
import xxhash

conn_args = {
    'host':'127.0.0.1',
    'port':'5432',
    'database':'sca_repository_dev_250815',
    'user':'sca',
    'password':'sca.25mnb'
    }

# Query for sessions. Dataprovider 2 is LANIA test user
#SESSIONS_QRY = """SELECT cs.uid_session, cs.session_date, session_number, session_notes, cup_description, dataprovider_id
#    FROM cupping_session cs WHERE dataprovider_id <> 2 AND LEFT(uid_session::text,1) LIKE 'f'"""

SESSIONS_QRY = """SELECT cs.uid_session, cs.session_date, session_number, session_notes, cup_description, dataprovider_id
    FROM cupping_session cs WHERE dataprovider_id <> 2"""

ASSESSMENTS_PHYS_QRY = """SELECT ap.uid_assessment,ap.assessment_date, ap.assessment_type, ap.is_blind, ap.purpose, ap.coffee_color, 
    ap.appearence, ap.description, ap.bean_size, ap.moisture_percentage, ap.chemical_description, ap.water_activity
    FROM assessment_physical ap WHERE ap.uid_session=%(session_uid)s"""

ASSESSMENTS_AFF_QRY = """SELECT 
    a.uid_assessment,
    a.score,
    a.has_defect_moldy,
    a.has_defect_phenolic,
    a.has_defect_potato,
    COALESCE(z.num_defects_cups, 0::bigint) AS num_defects_cups,
    COALESCE(z.num_non_uniforms_cups, 0::bigint) AS num_non_uniform_cups,
    v.fragrance,
    v.aroma,
    v.flavor,
    v.aftertaste,
    v.acidity,
    v.sweetness,
    v.mouthfeel,
    v.overall,
    w.sensory_description
   FROM assessment_affective a
     
     LEFT JOIN ( SELECT x.uid_assessment,
            count(
                CASE
                    WHEN x.has_defective THEN 1
                    ELSE NULL::integer
                END) AS num_defects_cups,
            count(
                CASE
                    WHEN x.is_non_uniform THEN 1
                    ELSE NULL::integer
                END) AS num_non_uniforms_cups
           FROM affective_defect x
          GROUP BY x.uid_assessment) z ON z.uid_assessment = a.uid_assessment
     LEFT JOIN ( SELECT y.uid_assessment,
            COALESCE(max(y.impression_of_quality) FILTER (WHERE y.sensory_name::text = 'Fragrance'::text), 0) AS fragrance,
            COALESCE(max(y.impression_of_quality) FILTER (WHERE y.sensory_name::text = 'Aroma'::text), 0) AS aroma,
            COALESCE(max(y.impression_of_quality) FILTER (WHERE y.sensory_name::text = 'Flavor'::text), 0) AS flavor,
            COALESCE(max(y.impression_of_quality) FILTER (WHERE y.sensory_name::text = 'Aftertaste'::text), 0) AS aftertaste,
            COALESCE(max(y.impression_of_quality) FILTER (WHERE y.sensory_name::text = 'Acidity'::text), 0) AS acidity,
            COALESCE(max(y.impression_of_quality) FILTER (WHERE y.sensory_name::text = 'Sweetness'::text), 0) AS sweetness,
            COALESCE(max(y.impression_of_quality) FILTER (WHERE y.sensory_name::text = 'Mouthfeel'::text), 0) AS mouthfeel,
            COALESCE(max(y.impression_of_quality) FILTER (WHERE y.sensory_name::text = 'Overall'::text), 0) AS overall
           FROM affective_values y
          GROUP BY y.uid_assessment) v ON v.uid_assessment = a.uid_assessment
     LEFT JOIN ( SELECT aa.uid_assessment,
            json_object_agg(DISTINCT ss.sections, dd.comments) AS sensory_description
           FROM assessment_affective aa
             JOIN affective_values bb ON aa.uid_assessment = bb.uid_assessment
             JOIN sensory_attribute ss ON ss.name::text = bb.sensory_name::text
             LEFT JOIN affective_description dd ON bb.description_id = dd.description_id
          WHERE ss.is_affective = true AND dd.comments IS NOT NULL
          GROUP BY aa.uid_assessment) w ON w.uid_assessment = a.uid_assessment
    WHERE a.uid_session=%(session_uid)s
 """

ASSESSMENTS_DESC_QRY = """SELECT
    a.uid_assessment,
    a.assessment_date,
    a.assessment_type,
    a.purpose,
    a.additional_info,
    v.fragrance,
    v.aroma,
    v.flavor,
    v.aftertaste,
    v.acidity,
    v.sweetness,
    v.mouthfeel,
    w.elicited_descriptor
   FROM assessment_descriptive a
     LEFT JOIN ( SELECT y.uid_assessment,
            COALESCE(max(y.intensity) FILTER (WHERE y.sensory_name::text = 'Fragrance'::text), 0::numeric) AS fragrance,
            COALESCE(max(y.intensity) FILTER (WHERE y.sensory_name::text = 'Aroma'::text), 0::numeric) AS aroma,
            COALESCE(max(y.intensity) FILTER (WHERE y.sensory_name::text = 'Flavor'::text), 0::numeric) AS flavor,
            COALESCE(max(y.intensity) FILTER (WHERE y.sensory_name::text = 'Aftertaste'::text), 0::numeric) AS aftertaste,
            COALESCE(max(y.intensity) FILTER (WHERE y.sensory_name::text = 'Acidity'::text), 0::numeric) AS acidity,
            COALESCE(max(y.intensity) FILTER (WHERE y.sensory_name::text = 'Sweetness'::text), 0::numeric) AS sweetness,
            COALESCE(max(y.intensity) FILTER (WHERE y.sensory_name::text = 'Mouthfeel'::text), 0::numeric) AS mouthfeel
           FROM descriptive_values y
          GROUP BY y.uid_assessment) v ON v.uid_assessment = a.uid_assessment
     LEFT JOIN ( SELECT aa.uid_assessment,
            json_object_agg(DISTINCT ss.sections, dd.descriptor) AS elicited_descriptor
           FROM assessment_descriptive aa
             JOIN descriptive_values bb ON aa.uid_assessment = bb.uid_assessment
             JOIN sensory_attribute ss ON ss.name::text = bb.sensory_name::text
             LEFT JOIN elicited_descriptor dd ON bb.elicited_id = dd.elicited_id
          WHERE ss.is_descriptive = true AND dd.descriptor IS NOT NULL
          GROUP BY aa.uid_assessment) w ON w.uid_assessment = a.uid_assessment
    WHERE a.uid_session=%(session_uid)s
"""

ASSESSMENTS_CATA_QRY = """SELECT vac.uid_assessment,vac.full_cata
    FROM vw_assessments_cata vac JOIN assessment_descriptive ad ON vac.uid_assessment = ad.uid_assessment
  WHERE ad.uid_session = %(session_uid)s
"""

HASH_QRY = """SELECT * FROM hashed_sessions WHERE hash=%(hash)s"""
HASH_INSERT = """INSERT INTO hashed_sessions(hash, uid_session) VALUES(%(hash)s, %(session_uid)s)"""
HASH_UPDATE = """UPDATE hashed_sessions SET repeats=%(reps)s WHERE hash=%(hash)s"""

def record_to_str(as_t: tuple) -> str:
    return ",".join([str(d) for d in as_t])
# MAIN PROGRAM
xh64 = xxhash.xxh64('xxhash', seed=0xa1b2c3d4)


try:
    pg_connection = psycopg2.connect(**conn_args)
    pg_connection.autocommit = True
    print(f'DB in {pg_connection.encoding}')
    cursor = pg_connection.cursor()
    cursor.execute(SESSIONS_QRY)
    session_counter = 0
    phys_counter = 0
    aff_counter = 0
    desc_counter = 0
    repeats_counter = 0
    while True:
        session_counter += 1
        session = cursor.fetchone()
        if session is None:
            break
        session_uid = session[0]
        session_str = record_to_str(session[1:])
        assessments:dict[str,str] = dict()
        as_cursor = pg_connection.cursor()
        as_cursor.execute(ASSESSMENTS_PHYS_QRY, {"session_uid": session_uid})
        phys_assessments = as_cursor.fetchall()
        if phys_assessments:
            phys_counter += 1
            for p_a in phys_assessments:
                assessments[p_a[0]] = assessments.get(p_a[0],"") + record_to_str(p_a[1:])
        as_cursor.execute(ASSESSMENTS_AFF_QRY,{"session_uid": session_uid})
        aff_assessments = as_cursor.fetchall()
        if aff_assessments:
            aff_counter += 1
            for a_a in aff_assessments:
                assessments[a_a[0]] = assessments.get(a_a[0],"") + record_to_str(a_a[1:])
        as_cursor.execute(ASSESSMENTS_DESC_QRY, {"session_uid": session_uid})
        desc_assessments = as_cursor.fetchall()
        if desc_assessments:
            desc_counter += 1
            for d_a in desc_assessments:
                assessments[d_a[0]] = assessments.get(d_a[0],"") + record_to_str(d_a[1:])
        as_cursor.execute(ASSESSMENTS_CATA_QRY, {"session_uid": session_uid})
        cata_assessments = as_cursor.fetchall()
        if cata_assessments:
            for c_a in cata_assessments:
                assessments[c_a[0]] = assessments.get(c_a[0],"") + record_to_str(c_a[1:])
        if assessments:
            as_strs = list(assessments.values())
            as_strs.sort(key=len)
            session_str = session_str + ";".join(as_strs)
            xh64.reset()
            xh64.update(session_str)
            hash = xh64.intdigest() - (1 << 63) ## Move to signed space
            as_cursor.execute(HASH_QRY, {"hash": hash})
            hashed_session = as_cursor.fetchone()
            if hashed_session:
                repeats_counter += 1
                reps = hashed_session[2]
                as_cursor.execute(HASH_UPDATE, {"hash":hash, "reps":reps+1})
            else:
                as_cursor.execute(HASH_INSERT, {"hash":hash, "session_uid":session_uid})

    print(f"{session_counter} sessions")
    print(f"{phys_counter} with physical assessments")
    print(f"{aff_counter} with affective assessments")
    print(f"{desc_counter} with descriptive assessments")
    print(f"{repeats_counter} repeats")
except (Exception, psycopg2.Error) as error:
    print('DB error:', error)