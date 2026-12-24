package com.example.data

import com.example.model.CareerRoadmap
import com.example.model.CertificationCourse
import com.example.model.CertificationRoadmap
import com.example.model.EducationRecommendation
import com.example.model.EducationVerdict
import com.example.model.EntryBarrier

internal object CareerRoadmapsA {
    val entries: List<CareerRoadmap> = listOf(
        // 1. I.T. & Tech
        CareerRoadmap(
            careerId = "it_helpdesk",
            overview = "Front-line technical support troubleshooting hardware, Windows/Mac OS, email, and basic networking for employees or customers.",
            typicalEntryTimeline = "2 – 6 months",
            barriers = listOf(
                EntryBarrier("Certification Screening", "Most employers filter resumes using ATS for CompTIA A+ or Google IT Support before interviewing.", "Medium"),
                EntryBarrier("No Ticketing Experience", "Hiring managers look for familiarity with ServiceNow, Jira, or Active Directory password resets.", "Medium"),
                EntryBarrier("Exam Fee Upfront", "CompTIA A+ requires passing two exams (Core 1 & 2) which cost around $500 total without student discounts.", "Low"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "CompTIA A+ (Core 1 & Core 2)", issuer = "CompTIA", isRequired = true,
                    estimatedCost = "$506 (2 exams)", timeToEarn = "2 – 4 months",
                    courses = listOf(
                        CertificationCourse("CompTIA A+ Complete Video Course", "Professor Messer (YouTube)", "40 hrs self-paced", "Free"),
                        CertificationCourse("CompTIA A+ Cert Prep Learning Path", "LinkedIn Learning via Jax Library", "32 hrs", "Free w/ library card"),
                    ),
                ),
                CertificationRoadmap(
                    name = "Google IT Support Professional", issuer = "Google / Coursera", isRequired = false,
                    estimatedCost = "Free via library / $49/mo", timeToEarn = "3 – 5 months",
                    courses = listOf(
                        CertificationCourse("Technical Support Fundamentals & Bits/Bytes", "Coursera (Google)", "5 courses · ~100 hrs", "Free w/ financial aid"),
                        CertificationCourse("IT Support Labs (Networking & OS)", "Coursera / Qwiklabs", "Included in track", "Included"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.TRADE_OR_CERT,
                headline = "Certifications beat a degree for entry-level IT",
                rationale = "Help desk teams care more about A+ knowledge, customer patience, and home-lab practice than a 4-year diploma. Spend months earning certs and income instead of tuition.",
                collegeOption = "FSCJ Computer Information Technology A.S. (2 yrs) helps if you want employer-eligible credits and later transfer options.",
                universityOption = "UNF B.S. in IT or Computer Science (4 yrs) only pays off if you plan to target software engineering or IT management.",
                estimatedTime = "3 – 6 months (Cert route)",
            ),
        ),
        CareerRoadmap(
            careerId = "web_developer",
            overview = "Builds and maintains websites and web applications using HTML, CSS, JavaScript, React, and backend APIs.",
            typicalEntryTimeline = "6 – 12 months",
            barriers = listOf(
                EntryBarrier("High Competition for Junior Roles", "Entry-level applicants outnumber openings, making deployed real-world projects essential.", "High"),
                EntryBarrier("Technical Interviews", "Expect live coding exercises, debugging tasks, and questions on Git, REST APIs, and DOM logic.", "Medium"),
                EntryBarrier("Continuous Stack Churn", "Frameworks evolve rapidly, requiring steady weekly self-study outside work hours.", "Low"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "Responsive Web & JavaScript Cert", issuer = "freeCodeCamp", isRequired = false,
                    estimatedCost = "Free", timeToEarn = "3 – 5 months",
                    courses = listOf(
                        CertificationCourse("Responsive Web Design (HTML/CSS)", "freeCodeCamp", "300 hrs project-based", "Free"),
                        CertificationCourse("JavaScript Algorithms & Data Structures", "freeCodeCamp", "300 hrs project-based", "Free"),
                    ),
                ),
                CertificationRoadmap(
                    name = "Meta Front-End Developer Cert", issuer = "Meta / Coursera", isRequired = false,
                    estimatedCost = "$49/mo or financial aid", timeToEarn = "4 – 7 months",
                    courses = listOf(
                        CertificationCourse("React Basics & Advanced React", "Coursera (Meta)", "8 weeks", "Free w/ aid"),
                        CertificationCourse("Version Control with Git & GitHub", "Coursera / The Odin Project", "2 – 3 weeks", "Free"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.EITHER_PATH,
                headline = "Portfolio first; University unlocks bigger employers",
                rationale = "Small agencies and startups hire self-taught devs with strong deployed GitHub projects. Large banks and defense contractors in Jacksonville often still screen for a B.S. in CS.",
                collegeOption = "FSCJ Computer Programming & Analysis A.S. (2 yrs) offers low tuition and structured coding labs.",
                universityOption = "UNF B.S. in Computing & Information Sciences (4 yrs) gives internships, alumni networks, and higher starting ceilings.",
                estimatedTime = "6 – 12 mo (Self-taught) or 4 yrs (BS)",
            ),
        ),
        CareerRoadmap(
            careerId = "data_analyst",
            overview = "Cleans, queries, and visualizes business data using SQL, Excel, Python, and BI dashboards to guide company decisions.",
            typicalEntryTimeline = "4 – 9 months",
            barriers = listOf(
                EntryBarrier("SQL & Spreadsheet Mastery", "Almost every interview includes a timed SQL join/aggregation query or Excel pivot challenge.", "Medium"),
                EntryBarrier("Business Storytelling Gap", "Employers reject dashboards that show charts without clear revenue or cost recommendations.", "Medium"),
                EntryBarrier("Degree Preferences in Finance", "Healthcare and banking employers in Jacksonville frequently prefer candidates with a quantitative degree.", "Medium"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "Google Data Analytics Professional", issuer = "Google / Coursera", isRequired = false,
                    estimatedCost = "Free via Jax Library / $49/mo", timeToEarn = "3 – 6 months",
                    courses = listOf(
                        CertificationCourse("Foundations & Ask Questions to Make Decisions", "Coursera (Google)", "4 weeks", "Free w/ Jax Library"),
                        CertificationCourse("Process, Analyze & Share Data (SQL, R, Tableau)", "Coursera (Google)", "12 weeks", "Included"),
                    ),
                ),
                CertificationRoadmap(
                    name = "Microsoft Power BI Data Analyst (PL-300)", issuer = "Microsoft", isRequired = false,
                    estimatedCost = "$165 exam", timeToEarn = "1 – 2 months",
                    courses = listOf(
                        CertificationCourse("PL-300 Official Learning Path", "Microsoft Learn", "35 hrs", "Free"),
                        CertificationCourse("Data Modeling & DAX Practice Labs", "Maven Analytics / SQLZoo", "25 hrs", "Free – $39/mo"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.UNIVERSITY,
                headline = "University helps long-term, College+Cert works fast",
                rationale = "While motivated career-switchers break in with SQL portfolios and PL-300, a bachelor's in Business, Stats, or Information Systems makes passing corporate HR filters much easier.",
                collegeOption = "FSCJ A.A. in Business/Analytics + PL-300 & Google Cert lets you start as a reporting coordinator in ~6–12 months.",
                universityOption = "UNF B.B.A. in Business Analytics or B.S. in Statistics (4 yrs) opens top FinTech and healthcare analytics tracks.",
                estimatedTime = "6 – 9 mo (Cert) or 4 yrs (BS)",
            ),
        ),
        CareerRoadmap(
            careerId = "cyber_analyst",
            overview = "Monitors alerts, hunts threats, responds to security incidents, and hardens networks against cyberattacks.",
            typicalEntryTimeline = "12 – 24 months",
            barriers = listOf(
                EntryBarrier("Rarely True Entry-Level", "Most SOC roles expect 1–2 years of IT Help Desk, networking, or system admin experience first.", "High"),
                EntryBarrier("Security Clearance / Background", "Defense and FinTech roles require spotless background checks and sometimes U.S. citizenship.", "High"),
                EntryBarrier("Hands-On Tool Familiarity", "Employers test SIEM log reading (Splunk, Sentinel), Wireshark packet analysis, and Linux CLI.", "Medium"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "CompTIA Security+ (SY0-701)", issuer = "CompTIA", isRequired = true,
                    estimatedCost = "$404 exam", timeToEarn = "2 – 4 months",
                    courses = listOf(
                        CertificationCourse("Security+ SY0-701 Complete Course", "Professor Messer / UWF Cyber", "30 hrs", "Free"),
                        CertificationCourse("SOC Level 1 Learning Path", "TryHackMe", "40 hrs hands-on", "Free tier – $14/mo"),
                    ),
                ),
                CertificationRoadmap(
                    name = "CompTIA CySA+ (or BTL1)", issuer = "CompTIA / Security Blue Team", isRequired = false,
                    estimatedCost = "$404 – $500", timeToEarn = "3 – 5 months",
                    courses = listOf(
                        CertificationCourse("CySA+ Exam Prep & SIEM Labs", "Jason Dion (Udemy) / Splunk Free", "35 hrs", "$15 – Free"),
                        CertificationCourse("Blue Team Junior Analyst Bundle", "Security Blue Team", "20 hrs", "Free intro track"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.EITHER_PATH,
                headline = "Certs + IT experience trump a standalone degree",
                rationale = "Security+ plus 1 year of Help Desk beats a degree with zero hands-on skill. However, pairing a Florida cyber bachelor's with internships streamlines entry into Fortune 500 SOCs.",
                collegeOption = "FSCJ Cybersecurity A.S. (2 yrs) + Security+ keeps debt minimal and aligns directly with DoD 8140 baselines.",
                universityOption = "UNF or UWF B.S. in Cybersecurity (4 yrs) adds federal grant programs, lab ranges, and direct contractor pipelines.",
                estimatedTime = "1 – 2 yrs (IT + Cert) or 4 yrs (BS)",
            ),
        ),
        CareerRoadmap(
            careerId = "cloud_engineer",
            overview = "Automates cloud infrastructure, CI/CD deployment pipelines, containers, and uptime monitoring on AWS, Azure, or GCP.",
            typicalEntryTimeline = "18 – 36 months",
            barriers = listOf(
                EntryBarrier("Prior IT or Dev Experience Needed", "Almost all cloud roles hire former sysadmins, network techs, or software engineers—not raw beginners.", "High"),
                EntryBarrier("Broad Technical Stack", "Requires Linux, networking, Terraform/IaC, Docker/Kubernetes, and Python or Bash scripting.", "High"),
                EntryBarrier("On-Call Production Pressure", "Outages affect live customer systems and require calm debugging under pressure.", "Medium"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "AWS Certified Solutions Architect – Associate", issuer = "Amazon Web Services", isRequired = true,
                    estimatedCost = "$150 exam", timeToEarn = "2 – 3 months",
                    courses = listOf(
                        CertificationCourse("AWS Cloud Essentials & Architecting", "AWS Skill Builder", "35 hrs", "Free tier"),
                        CertificationCourse("Hands-On Cloud Architect Labs", "Stephane Maarek / Cloud Resume Challenge", "30 hrs", "Free – $20"),
                    ),
                ),
                CertificationRoadmap(
                    name = "HashiCorp Terraform Associate / CKA", issuer = "HashiCorp / CNCF", isRequired = false,
                    estimatedCost = "$70.50 – $395", timeToEarn = "2 – 4 months",
                    courses = listOf(
                        CertificationCourse("Terraform Getting Started Tutorials", "HashiCorp Developer Learn", "15 hrs", "Free"),
                        CertificationCourse("Docker & Kubernetes Basics", "KodeKloud / freeCodeCamp", "25 hrs", "Free – $29/mo"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.UNIVERSITY,
                headline = "University + real cloud labs gives the strongest ceiling",
                rationale = "Senior cloud engineers earn $110k–$155k+. A CS/IT bachelor's helps clear automated HR screens early, though seasoned Linux admins can cross over purely on AWS certs and labs.",
                collegeOption = "FSCJ Network Systems A.S. + AWS certs works if transitioning from existing IT support or military experience.",
                universityOption = "UNF B.S. in Computer Science or IT (4 yrs) builds algorithms, OS internals, and networking fundamentals.",
                estimatedTime = "2 – 3 yrs (Bridge) or 4 yrs (BS)",
            ),
        ),

        // 2. Healthcare
        CareerRoadmap(
            careerId = "patient_transport",
            overview = "Safely moves patients between rooms, imaging, ER, and surgical suites using wheelchairs, stretchers, and hospital beds.",
            typicalEntryTimeline = "2 – 6 weeks",
            barriers = listOf(
                EntryBarrier("Background Check & Immunizations", "Hospitals require Level 2 fingerprints, drug screen, TB test, and proof of MMR/Hep-B/flu vaccines.", "Medium"),
                EntryBarrier("Physical Stamina", "Expect 12,000–20,000 steps per shift plus safely pushing heavy stretchers and assisting transfers.", "Medium"),
                EntryBarrier("Rotating Shifts", "Entry hires frequently work nights, weekends, or holidays to gain hospital seniority.", "Low"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "AHA Basic Life Support (BLS)", issuer = "American Heart Association", isRequired = true,
                    estimatedCost = "$65 – $95", timeToEarn = "1 day (4 hrs)",
                    courses = listOf(
                        CertificationCourse("HeartCode BLS Online + Skills Check", "American Heart Association", "3 – 4 hrs", "$35 online + ~$50 check"),
                        CertificationCourse("In-Person BLS Provider Class", "FSCJ / First Coast CPR Jax", "4 hrs", "$75 – $90"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.TRADE_OR_CERT,
                headline = "Zero college needed — use hospital tuition aid later",
                rationale = "A high school diploma and BLS get you inside Baptist Health, Mayo Clinic, or UF Health immediately—where employer tuition reimbursement can pay for your nursing or radiology degree.",
                collegeOption = "Skip tuition upfront; enroll part-time in FSCJ once hired using hospital tuition benefits.",
                universityOption = "No university degree required. Only pursue a BSN later if your goal is Registered Nursing.",
                estimatedTime = "1 day – 1 month",
            ),
        ),
        CareerRoadmap(
            careerId = "cna_medical_assistant",
            overview = "Assists nurses and physicians with vital signs, patient hygiene, EKGs, intake charting, and bedside care.",
            typicalEntryTimeline = "4 – 12 weeks (CNA) / 9 mos (MA)",
            barriers = listOf(
                EntryBarrier("State Exam & Clinical Skills", "Florida requires passing both a written test and a graded hands-on patient care skills check.", "Medium"),
                EntryBarrier("Emotional & Physical Burnout", "Short-staffed facilities involve heavy lifting, bathing patients, and fast-paced clinic rooms.", "High"),
                EntryBarrier("Immunization & Level 2 Screening", "Strict AHCA background clearance and current vaccination records are mandatory before clinicals.", "Medium"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "Florida CNA License (Prometric)", issuer = "FL Board of Nursing", isRequired = true,
                    estimatedCost = "$155 exam + screening", timeToEarn = "4 – 8 weeks",
                    courses = listOf(
                        CertificationCourse("CNA Career Certificate Program", "FSCJ Workforce Education", "120 hrs (4 – 6 wks)", "$800 – $1,200 (WIOA eligible)"),
                        CertificationCourse("CNA Exam Prep & Skills Videos", "NurseHub / 4YourCNA", "15 hrs", "Free – $20"),
                    ),
                ),
                CertificationRoadmap(
                    name = "Certified Clinical Medical Assistant (CCMA)", issuer = "NHA", isRequired = false,
                    estimatedCost = "$160 exam", timeToEarn = "6 – 9 months",
                    courses = listOf(
                        CertificationCourse("Medical Assisting Diploma", "FSCJ / Florida Career College", "9 – 12 mos", "$3k – $16k (compare aid)"),
                        CertificationCourse("NHA CCMA Study Portal & Practice Tests", "NHA", "40 hrs", "$85"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.TRADE_OR_CERT,
                headline = "Short vocational certificate beats college debt",
                rationale = "Spending 4 years on a degree to earn $20/hr makes zero financial sense. A 6-week FSCJ CNA program gets you working fast and unlocks hospital tuition assistance for RN school.",
                collegeOption = "FSCJ technical certificate or A.S. credits give a clean ladder toward LPN or RN later.",
                universityOption = "Not needed for CNA/MA. Reserve university tuition for BSN Nursing or Physician Assistant tracks.",
                estimatedTime = "1 – 3 months (CNA)",
            ),
        ),
        CareerRoadmap(
            careerId = "pharmacy_tech",
            overview = "Prepares prescriptions, manages inventory, verifies insurance claims, and compounds medications under pharmacist supervision.",
            typicalEntryTimeline = "3 – 6 months",
            barriers = listOf(
                EntryBarrier("Florida Board Registration", "Florida requires completing a Board-approved training program before applying for RPhT registration.", "Medium"),
                EntryBarrier("Pharmacy Math & Drug Names", "Memorizing top 200 brand/generic drugs and dosage conversions requires disciplined study.", "Medium"),
                EntryBarrier("Retail Pace & Customer Stress", "Retail counters deal with insurance rejections, shortages, and impatient customers daily.", "Low"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "FL Registered Pharmacy Tech (RPhT)", issuer = "Florida Board of Pharmacy", isRequired = true,
                    estimatedCost = "$105 state app + fingerprints", timeToEarn = "3 – 6 months",
                    courses = listOf(
                        CertificationCourse("Employer-Sponsored Technician Training", "CVS / Walgreens / UF Health Jax", "3 – 6 mos", "Free (paid while training)"),
                        CertificationCourse("Pharmacy Technician Applied Tech Diploma", "FSCJ", "1050 hrs", "$3,000 – $4,000 (aid eligible)"),
                    ),
                ),
                CertificationRoadmap(
                    name = "PTCB Certified Pharmacy Technician (CPhT)", issuer = "PTCB", isRequired = false,
                    estimatedCost = "$129 exam", timeToEarn = "2 – 3 months prep",
                    courses = listOf(
                        CertificationCourse("Top 200 Drugs & Dosage Calculations", "Amanda PharmD (YouTube) / PTCB", "30 hrs", "Free"),
                        CertificationCourse("PTCB Official Practice Bank", "PTCB", "20 hrs", "$39"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.TRADE_OR_CERT,
                headline = "Paid employer training beats paying for college",
                rationale = "Never take out big student loans for a pharmacy tech certificate. Major chains and UF Health train you on the clock, then PTCB certification unlocks higher-paying hospital roles.",
                collegeOption = "FSCJ Pharmacy Tech program is solid only if grants/Bright Futures cover tuition and you want lab training.",
                universityOption = "University (PharmD) is only required if you decide to become a licensed Pharmacist (6–8 yrs).",
                estimatedTime = "3 – 6 months",
            ),
        ),
        CareerRoadmap(
            careerId = "rad_tech",
            overview = "Operates X-ray, fluoroscopy, and diagnostic imaging machines to capture clear scans for physicians and trauma teams.",
            typicalEntryTimeline = "2 – 2.5 years",
            barriers = listOf(
                EntryBarrier("Competitive Program Admissions", "FSCJ and Florida radiography programs require anatomy/math prereqs and strong GPAs to enter.", "High"),
                EntryBarrier("Full-Time Unpaid Clinical Rotations", "Students complete ~1,000+ supervised hospital clinical hours, limiting daytime job flexibility.", "High"),
                EntryBarrier("Radiation Safety & ARRT Exam", "Must pass a rigorous national board covering physics, positioning, and patient protection.", "Medium"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "ARRT Radiography (R.T.(R))", issuer = "ARRT", isRequired = true,
                    estimatedCost = "$225 exam", timeToEarn = "24 months (A.S. degree)",
                    courses = listOf(
                        CertificationCourse("Radiography A.S. (Didactic + Clinicals)", "FSCJ / St. Johns River State", "2 yrs", "$7k – $9k in-state total"),
                        CertificationCourse("RadTechBootCamp & Clover Learning", "Clover Learning", "60 hrs review", "$29/mo"),
                    ),
                ),
                CertificationRoadmap(
                    name = "Florida General Radiographer License", issuer = "FL Dept. of Health", isRequired = true,
                    estimatedCost = "$100 – $150 app", timeToEarn = "2 – 4 wks post-ARRT",
                    courses = listOf(
                        CertificationCourse("HIV/AIDS & FL Radiation Laws CE", "ASRT / Florida Health Approved", "4 hrs", "$20 – $40"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.COMMUNITY_COLLEGE,
                headline = "2-Year Community College is the clear winner",
                rationale = "Hospitals pay the exact same starting wage ($68k–$88k) for an FSCJ 2-year A.S. as a 4-year bachelor's. You earn 2 extra years of full pay with far less tuition debt.",
                collegeOption = "FSCJ Radiography A.S. (2 yrs, ~$8k total before aid) meets full ARRT eligibility with top Jax clinical sites.",
                universityOption = "B.S. in Radiologic Sciences (4 yrs) only helps much later if aiming for hospital imaging management.",
                estimatedTime = "2 – 2.5 years",
            ),
        ),
        CareerRoadmap(
            careerId = "registered_nurse",
            overview = "Provides direct clinical care, administers medications, manages patient plans, and coordinates across hospital medical teams.",
            typicalEntryTimeline = "2 – 4 years",
            barriers = listOf(
                EntryBarrier("Heavy Prerequisite Gatekeeping", "Anatomy & Physiology I/II, Microbiology, and TEAS/HESI entrance exams filter applicants strictly.", "High"),
                EntryBarrier("Intense Clinical Workload", "12-hour shifts, high emotional stress, night rotations, and strict documentation accuracy are standard.", "High"),
                EntryBarrier("NCLEX-RN Licensure Exam", "Must pass a tough adaptive national board exam before practicing independently in Florida.", "Medium"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "NCLEX-RN & Florida RN License", issuer = "NCSBN / FL Board of Nursing", isRequired = true,
                    estimatedCost = "$200 exam + $110 state fee", timeToEarn = "2 yrs (ASN) – 4 yrs (BSN)",
                    courses = listOf(
                        CertificationCourse("Associate of Science in Nursing (ASN)", "FSCJ Nursing Program", "2 yrs (+ prereqs)", "$8k – $11k total"),
                        CertificationCourse("UWorld or Archer NCLEX-RN Review", "UWorld / Mark Klimek Lectures", "60 – 100 hrs", "Free – $139"),
                    ),
                ),
                CertificationRoadmap(
                    name = "AHA BLS + ACLS (Acute Care)", issuer = "American Heart Association", isRequired = true,
                    estimatedCost = "$180 – $280", timeToEarn = "2 days",
                    courses = listOf(
                        CertificationCourse("ACLS Provider Course", "AHA / Hospital Orientation", "12 – 16 hrs", "Often free w/ hospital hire"),
                        CertificationCourse("ECG & Pharmacology Rhythm Prep", "ICU Advantage (YouTube)", "15 hrs", "Free"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.COMMUNITY_COLLEGE,
                headline = "Start with 2-year ASN, let hospitals pay your BSN",
                rationale = "Both ASN and BSN grads take the exact same NCLEX-RN. Getting your ASN at FSCJ puts you at $75k+ two years sooner—then Baptist, Mayo, or UF Health pay for your online RN-to-BSN.",
                collegeOption = "FSCJ ASN (2 yrs) = fastest, cheapest route to RN paycheck and hospital tuition reimbursement.",
                universityOption = "UNF B.S.N. (4 yrs) is great with Bright Futures/scholarships and opens Magnet hospitals & grad school immediately.",
                estimatedTime = "2 yrs (ASN) to 4 yrs (BSN)",
            ),
        ),

        // 3. Skilled Trades
        CareerRoadmap(
            careerId = "apprentice_electrician",
            overview = "Installs, bends conduit, pulls wire, and tests electrical panels under a licensed Journeyman or Master Electrician.",
            typicalEntryTimeline = "1 – 3 months to start; 4 yrs to Journeyman",
            barriers = listOf(
                EntryBarrier("Algebra & Aptitude Test", "Union apprenticeships (IBEW) test reading comprehension and high-school algebra before interviews.", "Medium"),
                EntryBarrier("Physical & Weather Conditions", "Attics, trenches, ladders, and Florida summer heat demand stamina and reliable transportation.", "Medium"),
                EntryBarrier("Tool & Boot Upfront Costs", "Starting apprentices typically buy hand tools and safety boots ($250–$500) during year one.", "Low"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "Florida Electrical Apprenticeship Card", issuer = "IBEW Local 177 / FL DOE", isRequired = true,
                    estimatedCost = "Free / Paid to work", timeToEarn = "4 yrs (8,000 OJT hrs)",
                    courses = listOf(
                        CertificationCourse("IBEW Local 177 Inside Wireman Apprenticeship", "Jax Electrical JATC", "4 yrs paid OJT + nights", "Free tuition (union)"),
                        CertificationCourse("OSHA-10 Construction Safety", "CareerSafe / OSHA.com", "10 hrs online", "$25 – $59"),
                    ),
                ),
                CertificationRoadmap(
                    name = "Journeyman Electrician License (County/FL)", issuer = "Duval County / FL DBPR", isRequired = false,
                    estimatedCost = "$100 – $200 exam", timeToEarn = "After 4 yrs experience",
                    courses = listOf(
                        CertificationCourse("NEC National Electrical Code Prep", "Mike Holt Enterprises", "40 hrs", "Free videos – $149"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.TRADE_OR_CERT,
                headline = "Paid apprenticeship crushes college on ROI",
                rationale = "Instead of paying tuition for 4 years, you earn a rising paycheck while learning on real job sites and finish debt-free making $75k–$95k+ as a Journeyman.",
                collegeOption = "FSCJ Electrical pre-apprentice classes only help if you want basics before applying to IBEW or NEFBA.",
                universityOption = "No university degree needed unless aiming for Electrical Engineering design ($90k+ desk work).",
                estimatedTime = "4 yrs paid on-the-job",
            ),
        ),
        CareerRoadmap(
            careerId = "hvac_tech",
            overview = "Installs, diagnoses, and repairs residential and commercial air conditioning, heat pumps, and refrigeration systems.",
            typicalEntryTimeline = "3 – 12 months",
            barriers = listOf(
                EntryBarrier("EPA 608 Federal Requirement", "Federal law forbids buying or handling refrigerants without passing the EPA Section 608 exam.", "Medium"),
                EntryBarrier("Extreme Summer Heat & On-Call", "Florida attics hit 130°F+ and peak July–August calls mean mandatory overtime and weekend standby.", "High"),
                EntryBarrier("Clean Driving Record", "Service techs drive company vans daily, so DUIs or suspended licenses block most hires.", "Medium"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "EPA Section 608 Universal", issuer = "U.S. EPA Approved Provider", isRequired = true,
                    estimatedCost = "$25 – $50 exam", timeToEarn = "1 – 4 weeks",
                    courses = listOf(
                        CertificationCourse("EPA 608 Universal Prep", "SkillCat App (Official EPA)", "15 hrs mobile", "Free – $10/mo"),
                        CertificationCourse("HVAC/R Career Certificate", "FSCJ / NEFBA", "6 – 12 mos", "$2.5k – $4.5k (aid eligible)"),
                    ),
                ),
                CertificationRoadmap(
                    name = "NATE Ready-to-Work / Core Cert", issuer = "NATE", isRequired = false,
                    estimatedCost = "$100 – $175", timeToEarn = "1 – 2 months",
                    courses = listOf(
                        CertificationCourse("HVAC School Fundamentals Podcast & Course", "HVAC School (Bryan Orr)", "25 hrs", "Free"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.TRADE_OR_CERT,
                headline = "Trade school or apprenticeship beats any degree",
                rationale = "Florida's year-round AC demand makes certified techs recession-proof. A 6–12 month certificate or paid helper role puts you on track for $65k–$95k+ without university debt.",
                collegeOption = "FSCJ HVAC/R technical certificate offers lab rigs, EPA testing, and local employer recruiting.",
                universityOption = "Only consider a university degree if pursuing Mechanical Engineering for commercial building systems.",
                estimatedTime = "6 – 12 months",
            ),
        ),
        CareerRoadmap(
            careerId = "welder_fabricator",
            overview = "Joins structural steel, ship hulls, pipes, and aluminum components using MIG, TIG, and Stick welding processes.",
            typicalEntryTimeline = "4 – 12 months",
            barriers = listOf(
                EntryBarrier("Live Weld Test Interview", "Employers hand you a torch and inspect your bead quality with bend tests or X-rays before hiring.", "High"),
                EntryBarrier("Health & Safety Hazards", "Fumes, UV flash burns, sparks, loud shipyards, and confined spaces require strict PPE discipline.", "High"),
                EntryBarrier("Gear & Hood Investment", "Personal auto-darkening helmet, leather jacket, gloves, and boots cost $300–$700.", "Low"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "AWS D1.1 Structural Welding Cert", issuer = "American Welding Society", isRequired = true,
                    estimatedCost = "$200 – $400 test", timeToEarn = "4 – 9 months",
                    courses = listOf(
                        CertificationCourse("Welding Technology Career Certificate", "FSCJ Welding Lab", "1,050 hrs (9 – 12 mos)", "$3.5k – $5k (WIOA eligible)"),
                        CertificationCourse("MIG/TIG/Stick Theory & Blueprint Prep", "Weld.com / Welding Tips & Tricks", "30 hrs", "Free"),
                    ),
                ),
                CertificationRoadmap(
                    name = "OSHA-10 / Maritime Safety", issuer = "OSHA", isRequired = false,
                    estimatedCost = "$25 – $65", timeToEarn = "2 days",
                    courses = listOf(
                        CertificationCourse("OSHA-10 Maritime / General Industry", "OSHA.com / BAE Systems Onboarding", "10 hrs", "$25 – $65"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.TRADE_OR_CERT,
                headline = "Hands-on welding lab beats college classrooms",
                rationale = "Welders are paid purely on arc quality and certifications, not diplomas. Jax shipyards and contractors hire straight from FSCJ's welding booths and union pipefitter halls.",
                collegeOption = "FSCJ Welding Career Cert (non-degree) prioritizes 80%+ booth time instead of general-ed classes.",
                universityOption = "Only needed if aiming for Welding Engineering / Metallurgy ($100k+ lab/design careers).",
                estimatedTime = "6 – 12 months",
            ),
        ),
        CareerRoadmap(
            careerId = "licensed_plumber",
            overview = "Installs and repairs potable water, drainage, gas lines, fixtures, and commercial mechanical piping.",
            typicalEntryTimeline = "1 – 2 months (Helper) / 4 yrs (Licensed)",
            barriers = listOf(
                EntryBarrier("4-Year Experience Requirement", "Becoming a licensed Journeyman Plumber requires thousands of documented field hours.", "Medium"),
                EntryBarrier("Dirty & Physical Workspaces", "Crawlspaces, excavation trenches, heavy cast-iron pipe, and emergency sewage calls come with the job.", "Medium"),
                EntryBarrier("Code Exam Complexity", "Florida Building Code – Plumbing exams require careful study of sizing, venting, and slope math.", "Medium"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "UA Local 234 Registered Apprentice", issuer = "United Association / FL DOE", isRequired = true,
                    estimatedCost = "Free (paid while training)", timeToEarn = "4 – 5 years",
                    courses = listOf(
                        CertificationCourse("Plumbers & Pipefitters Apprenticeship", "UA Local 234 Jacksonville", "5 yrs paid OJT + classes", "Free tuition"),
                        CertificationCourse("OSHA-10 Construction Safety", "CareerSafe", "10 hrs", "$25 – $59"),
                    ),
                ),
                CertificationRoadmap(
                    name = "Backflow Tester / MedGas Endorsement", issuer = "FL DEP / ASSE", isRequired = false,
                    estimatedCost = "$300 – $550", timeToEarn = "1 week",
                    courses = listOf(
                        CertificationCourse("Backflow Prevention Certification", "Florida Water & Pollution Control", "32 hrs", "$350 – $500"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.TRADE_OR_CERT,
                headline = "Apprenticeship wins decisively over college",
                rationale = "Plumbing yields one of the highest debt-free incomes in Florida. AI cannot replace hands inside a crawlspace, and master plumbers easily open lucrative service businesses.",
                collegeOption = "Only use short trade prep courses if you lack connections to enter a shop or union hall.",
                universityOption = "No university degree needed; consider business classes only when ready to run your own crew.",
                estimatedTime = "4 – 5 yrs paid training",
            ),
        ),
        CareerRoadmap(
            careerId = "diesel_mechanic",
            overview = "Diagnoses, services, and overhauls heavy-duty diesel engines, air brakes, hydraulics, and semi-truck electronics.",
            typicalEntryTimeline = "6 – 18 months",
            barriers = listOf(
                EntryBarrier("Starter Tool Box Investment", "Most shops require mechanics to supply their own rolling tool chest ($1,500–$4,000 over time).", "High"),
                EntryBarrier("Heavy Physical Effort", "Lifting truck tires, brake drums, and working beneath bays demands strength and joint care.", "Medium"),
                EntryBarrier("Computerized Engine Diagnostics", "Modern diesels rely heavily on laptop fault-code scanners, DEF emissions systems, and wiring.", "Medium"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "ASE Medium/Heavy Truck (T1–T8)", issuer = "ASE", isRequired = true,
                    estimatedCost = "$57 per test + $34 reg", timeToEarn = "1 – 2 yrs (with work exp)",
                    courses = listOf(
                        CertificationCourse("Diesel Systems Technology Certificate", "FSCJ Automotive & Diesel", "1,800 hrs (~18 mos)", "$5k – $6.5k (aid eligible)"),
                        CertificationCourse("ASE T2 Diesel Engine & T4 Brakes Prep", "Motor Age / Free ASE Practice", "20 hrs", "Free – $45"),
                    ),
                ),
                CertificationRoadmap(
                    name = "EPA Section 609 (Heavy A/C)", issuer = "EPA Approved (ASE/MACS)", isRequired = false,
                    estimatedCost = "$20 – $30", timeToEarn = "1 day",
                    courses = listOf(
                        CertificationCourse("Section 609 Motor Vehicle A/C Cert", "ASE Campus", "3 hrs", "$20"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.TRADE_OR_CERT,
                headline = "Technical certificate beats a 4-year degree",
                rationale = "Jacksonville's massive port and trucking corridors desperately need diesel techs. Fleet dealers (Rush, Penske, CSX) care about ASE certs and diagnostic speed—not university diplomas.",
                collegeOption = "FSCJ Diesel Tech Career Cert or A.S. (18–24 mos) includes OEM engine bays and recruiter days.",
                universityOption = "Not required. Only helpful for corporate fleet director or mechanical engineering roles.",
                estimatedTime = "1 – 1.5 years",
            ),
        ),

        // 4. Logistics
        CareerRoadmap(
            careerId = "warehouse_assoc",
            overview = "Picks, packs, scans, palletizes, and loads freight inside distribution centers and port fulfillment hubs.",
            typicalEntryTimeline = "1 – 2 weeks",
            barriers = listOf(
                EntryBarrier("Physical Production Quotas", "Long shifts standing on concrete lifting 30–50 lb boxes under timed pick-rate metrics.", "Medium"),
                EntryBarrier("Drug Screen & Reliability", "Zero-tolerance safety checks apply, especially around forklifts and conveyor machinery.", "Low"),
                EntryBarrier("Income Ceiling Without Certs", "Solo rent ($1,747/mo in Jax) is tight unless moving into forklift lead, QA, or CDL roles.", "Medium"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "OSHA Forklift Operator Card (PIT)", issuer = "OSHA 1910.178 / Employer", isRequired = false,
                    estimatedCost = "$50 – $120 (or free w/ hire)", timeToEarn = "1 – 2 days",
                    courses = listOf(
                        CertificationCourse("Powered Industrial Truck Safety Theory", "OSHA.com / SafetySkills", "4 hrs", "$50 – $75"),
                        CertificationCourse("Hands-On Forklift Evaluation", "Employer / CareerSource NEFL", "2 hrs", "Free w/ employer"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.TRADE_OR_CERT,
                headline = "No degree needed — use employer tuition benefits",
                rationale = "Start earning right away, grab a forklift card for +$2–$3/hr, and leverage tuition programs (e.g., Amazon Career Choice) to earn a free CDL, IT cert, or logistics A.S.",
                collegeOption = "Pair work with FSCJ Supply Chain certificates later to climb into supervisor pay ($56k+).",
                universityOption = "Unnecessary for warehouse roles. Only pursue if targeting corporate Supply Chain Management.",
                estimatedTime = "Immediate entry",
            ),
        ),
        CareerRoadmap(
            careerId = "delivery_courier",
            overview = "Routes and delivers parcels, medical supplies, or local freight using vans or non-CDL box trucks.",
            typicalEntryTimeline = "1 – 4 weeks",
            barriers = listOf(
                EntryBarrier("Motor Vehicle Record (MVR)", "Points, reckless tickets, or recent accidents automatically disqualify drivers under fleet insurance.", "High"),
                EntryBarrier("DOT Medical Card (Box Trucks)", "Vehicles over 10,001 lbs GVWR require passing a DOT physical every 2 years.", "Low"),
                EntryBarrier("Traffic & Stop Quotas", "Daily route timers, Florida thunderstorms, and frequent heavy door-to-door carries.", "Medium"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "DOT Medical Examiner's Certificate", issuer = "FMCSA Certified Examiner", isRequired = true,
                    estimatedCost = "$85 – $135", timeToEarn = "1 hour exam",
                    courses = listOf(
                        CertificationCourse("DOT Physical Preparation Checklist", "FMCSA Guide / Local Urgent Care", "1 hr", "Free info"),
                    ),
                ),
                CertificationRoadmap(
                    name = "Defensive Driving Certificate", issuer = "National Safety Council", isRequired = false,
                    estimatedCost = "$25 – $45", timeToEarn = "4 hours",
                    courses = listOf(
                        CertificationCourse("DDC-4 Defensive Driving Course", "NSC Online / FL DMV Approved", "4 hrs", "$25 – $45"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.TRADE_OR_CERT,
                headline = "Clean record + licenses beat any degree",
                rationale = "Delivery driving needs zero college. Treat it as a stepping stone to union courier routes (UPS) or upgrading to a CDL Class A for a $30k+ income jump.",
                collegeOption = "Skip college for courier work; save aid eligibility for a CDL grant or trade program.",
                universityOption = "No university degree needed.",
                estimatedTime = "1 – 4 weeks",
            ),
        ),
        CareerRoadmap(
            careerId = "cdl_driver",
            overview = "Operates 18-wheeler tractor-trailers hauling regional, dedicated, port container, or cross-country freight.",
            typicalEntryTimeline = "4 – 8 weeks (Age 21+ interstate)",
            barriers = listOf(
                EntryBarrier("Federal Age 21+ & Drug Clearinghouse", "FMCSA mandates strict random hair/urine drug tests and age 21+ for interstate freight.", "High"),
                EntryBarrier("ELDT Training Requirement", "You must finish a federally registered Entry-Level Driver Training school before taking the CDL exam.", "Medium"),
                EntryBarrier("Lifestyle & Time Away", "Early-career OTR routes keep drivers away from home 1–3 weeks at a time before landing local runs.", "Medium"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "Florida CDL Class A License", issuer = "FLHSMV / FMCSA", isRequired = true,
                    estimatedCost = "$3k – $6k (often WIOA Free)", timeToEarn = "4 – 6 weeks",
                    courses = listOf(
                        CertificationCourse("Commercial Driver Class A (ELDT)", "FSCJ / National Training (Jax)", "160 – 320 hrs", "Free w/ WIOA grant"),
                        CertificationCourse("CDL Prep Written Permit App", "CristCDL / CDL Prep", "15 hrs", "Free"),
                    ),
                ),
                CertificationRoadmap(
                    name = "HazMat / Tanker / TWIC Card", issuer = "TSA / FLHSMV", isRequired = false,
                    estimatedCost = "$125 (TWIC) + $86 (HazMat)", timeToEarn = "2 – 4 weeks",
                    courses = listOf(
                        CertificationCourse("ELDT HazMat Theory Course", "ELDTDiscovery / Carrier Prep", "6 hrs", "$25 – $60"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.TRADE_OR_CERT,
                headline = "5-week CDL school outperforms a 4-year degree",
                rationale = "With WIOA grants from CareerSource NEFL, you can qualify for a $65k–$95k/yr career in under 2 months—completely debt-free. TWIC opens high-paying JAXPORT container hauls.",
                collegeOption = "FSCJ's commercial driving program is non-degree and strictly focused on road/backing mastery.",
                universityOption = "No university degree needed to drive or eventually launch your own trucking LLC.",
                estimatedTime = "4 – 8 weeks",
            ),
        ),
        CareerRoadmap(
            careerId = "supply_chain_coord",
            overview = "Schedules shipments, tracks port containers, negotiates carrier rates, and resolves freight delays for manufacturers or 3PLs.",
            typicalEntryTimeline = "6 – 12 months",
            barriers = listOf(
                EntryBarrier("Spreadsheet & ERP Proficiency", "Daily work lives in Excel (VLOOKUP/pivots), TMS shipping portals, and SAP/NetSuite inventory logs.", "Medium"),
                EntryBarrier("High-Stress Disruption Handling", "Weather delays, missed dock slots, and customs holds require calm multi-tasking under tight deadlines.", "Medium"),
                EntryBarrier("Corporate Promotion Ceiling", "Director and VP roles in Jacksonville port/logistics firms often require a bachelor's degree.", "Medium"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "CSCP or CLTD Associate Prep", issuer = "ASCM (formerly APICS)", isRequired = false,
                    estimatedCost = "$1,200+ (employer sponsored)", timeToEarn = "3 – 6 months",
                    courses = listOf(
                        CertificationCourse("Supply Chain Principles Specialization", "Coursera (Georgia Tech)", "30 hrs", "Free to audit"),
                        CertificationCourse("ASCM Learning System (Supply Chain)", "ASCM", "50 hrs", "Often company-paid"),
                    ),
                ),
                CertificationRoadmap(
                    name = "Microsoft Excel Associate (MO-200)", issuer = "Microsoft", isRequired = false,
                    estimatedCost = "$100 exam", timeToEarn = "3 – 5 weeks",
                    courses = listOf(
                        CertificationCourse("Excel Skills for Business", "Coursera (Macquarie Univ.)", "25 hrs", "Free via library/audit"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.EITHER_PATH,
                headline = "College enters fast; University scales to $100k+",
                rationale = "Dispatchers and warehouse leads frequently move into coordinator roles with just Excel skill and reliability. For senior Logistics Manager roles, UNF's nationally ranked program shines.",
                collegeOption = "FSCJ Supply Chain Management A.S. (2 yrs) qualifies you for JAXPORT coordinator openings fast.",
                universityOption = "UNF B.B.A. in Transportation & Logistics (4 yrs) connects directly with CSX, Crowley, and Trailer Bridge.",
                estimatedTime = "2 yrs (AS) or 4 yrs (BBA)",
            ),
        ),
    )
}
