package com.example.data

import com.example.model.CareerRoadmap
import com.example.model.CertificationCourse
import com.example.model.CertificationRoadmap
import com.example.model.EducationRecommendation
import com.example.model.EducationVerdict
import com.example.model.EntryBarrier

internal object CareerRoadmapsB {
    val entries: List<CareerRoadmap> = listOf(
        // 5. Finance & Business
        CareerRoadmap(
            careerId = "bank_teller",
            overview = "Handles deposits, withdrawals, account troubleshooting, and basic product referrals inside retail bank or credit union branches.",
            typicalEntryTimeline = "2 – 6 weeks",
            barriers = listOf(
                EntryBarrier("Credit & Criminal Background", "Financial institutions strictly screen credit history, theft records, and bonding eligibility.", "High"),
                EntryBarrier("Cash Handling Accuracy", "Small drawer variances are tracked strictly and can trigger write-ups if repeated.", "Low"),
                EntryBarrier("Branch Cross-Sell Metrics", "Many banks score tellers on referring checking, loan, or credit-card appointments.", "Low"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "Bank Teller & Member Service Cert", issuer = "ABA / Credit Union Assoc.", isRequired = false,
                    estimatedCost = "Free w/ employer", timeToEarn = "2 – 4 weeks",
                    courses = listOf(
                        CertificationCourse("Foundations of Banking & Compliance", "American Bankers Assoc. / On-Job", "15 hrs", "Employer paid"),
                        CertificationCourse("Personal Finance & Excel Basics", "LinkedIn Learning via Jax Library", "12 hrs", "Free w/ library card"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.TRADE_OR_CERT,
                headline = "No degree required — great foot-in-the-door role",
                rationale = "VyStar, FIS, and major banks hire reliable high-school grads directly and frequently reimburse tuition toward Finance degrees or internal banker/underwriter tracks.",
                collegeOption = "Take part-time A.S. Finance/Business classes at FSCJ once employed with tuition aid.",
                universityOption = "Only needed later if aiming for Corporate Finance, Risk, or Commercial Lending.",
                estimatedTime = "2 – 6 weeks",
            ),
        ),
        CareerRoadmap(
            careerId = "bookkeeper",
            overview = "Records daily business transactions, reconciles bank statements, processes payroll, and manages invoices and A/P–A/R ledgers.",
            typicalEntryTimeline = "2 – 5 months",
            barriers = listOf(
                EntryBarrier("Accuracy & Trust Requirement", "Small businesses guard access to bank feeds closely—clean references and zero accounting errors matter.", "Medium"),
                EntryBarrier("Software Proficiency", "Almost every job listing expects QuickBooks Online plus solid Excel formulas.", "Medium"),
                EntryBarrier("Month-End Deadlines", "Reconciling overdue vendor bills and closing books creates busy monthly sprints.", "Low"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "Intuit Academy Bookkeeping Professional", issuer = "Intuit / Coursera", isRequired = false,
                    estimatedCost = "Free via Intuit Academy", timeToEarn = "2 – 4 months",
                    courses = listOf(
                        CertificationCourse("Bookkeeping Basics, Assets & Liabilities", "Intuit Academy", "30 hrs", "Free"),
                        CertificationCourse("QuickBooks Online ProAdvisor Cert", "Intuit Accountant Portal", "15 hrs", "Free"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.COMMUNITY_COLLEGE,
                headline = "Certs + 2-year college beat a 4-year degree here",
                rationale = "Small businesses and hybrid employers hire off QuickBooks certs and accuracy, not university pedigree. Only choose a 4-year track if planning to become a CPA.",
                collegeOption = "FSCJ Accounting Technology A.S. (2 yrs) builds payroll, tax, and software skills at low cost.",
                universityOption = "UNF B.B.A. in Accounting (4 yrs) only pays off if pursuing CPA licensure ($78k–$125k+).",
                estimatedTime = "3 – 5 mo (Cert) or 2 yrs (AS)",
            ),
        ),
        CareerRoadmap(
            careerId = "financial_analyst",
            overview = "Builds budgets, forecasts revenue, models financial risk, and prepares executive reports for FinTech, banking, or healthcare firms.",
            typicalEntryTimeline = "2 – 4 years",
            barriers = listOf(
                EntryBarrier("Degree Screening Filter", "FIS, Citi, and Fortune 500 employers in Jacksonville almost always filter out non-degree applicants.", "High"),
                EntryBarrier("Financial Modeling & Excel Depth", "Interviews routinely test 3-statement modeling, variance analysis, and PowerPoint synthesis.", "Medium"),
                EntryBarrier("Competitive Internship Pipeline", "Landing analyst offers straight out of school strongly favors candidates with junior-year internships.", "Medium"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "FMVA (Financial Modeling & Valuation)", issuer = "CFI", isRequired = false,
                    estimatedCost = "$497/yr", timeToEarn = "3 – 6 months",
                    courses = listOf(
                        CertificationCourse("Accounting & Excel Modeling Crash Course", "Corporate Finance Institute", "35 hrs", "Included in CFI"),
                        CertificationCourse("Financial Markets Foundations", "Coursera (Yale Univ.)", "30 hrs", "Free to audit"),
                    ),
                ),
                CertificationRoadmap(
                    name = "SIE (Securities Industry Essentials)", issuer = "FINRA", isRequired = false,
                    estimatedCost = "$80 exam", timeToEarn = "1 – 2 months",
                    courses = listOf(
                        CertificationCourse("FINRA SIE Complete Prep", "Kaplan / Achievable", "35 hrs", "$74 – $149"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.UNIVERSITY,
                headline = "4-Year University is strongly recommended",
                rationale = "Unlike trades or IT support, corporate finance remains heavily degree-gated. Starting with 2 years at FSCJ then transferring to UNF cuts total tuition cost in half.",
                collegeOption = "FSCJ A.A. (2 yrs) saves ~$15k+ on general-ed classes before transferring via Florida 2+2.",
                universityOption = "UNF B.B.A. in Finance (4 yrs) unlocks Citi, FIS, and Bank of America Jax rotational analyst cohorts.",
                estimatedTime = "4 years (or 2+2 transfer)",
            ),
        ),
        CareerRoadmap(
            careerId = "accountant_cpa",
            overview = "Prepares audited financial statements, corporate taxes, regulatory filings, and strategic financial guidance.",
            typicalEntryTimeline = "4 – 5 years",
            barriers = listOf(
                EntryBarrier("150 College Credit Rule (CPA)", "Florida requires 150 semester hours (30 beyond a standard bachelor's) plus upper-division accounting.", "High"),
                EntryBarrier("4-Part CPA Exam Rigor", "Average pass rates hover around ~50% per section, demanding 300–400 hours of dedicated study.", "High"),
                EntryBarrier("Tax / Audit Busy Season", "January–April hours commonly surge to 55–70 hrs/week in public accounting firms.", "Medium"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "Florida CPA License", issuer = "AICPA / FL Board of Accountancy", isRequired = true,
                    estimatedCost = "$1,500+ exams/fees", timeToEarn = "1 – 2 yrs post-grad",
                    courses = listOf(
                        CertificationCourse("B.B.A. / M.Acc. Accounting Program (150 cr)", "UNF Coggin College of Business", "4 – 5 yrs", "$25k – $35k in-state"),
                        CertificationCourse("Becker or Ninja CPA Review (FAR/AUD/REG/BAR)", "Becker / Ninja", "350 hrs", "$67/mo – $2,400"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.UNIVERSITY,
                headline = "University is legally required for CPA licensure",
                rationale = "There is no shortcut around Florida's 150-credit CPA rule. Smart path: knock out 60 credits cheaply at FSCJ, then finish Accounting + Master of Accountancy at UNF.",
                collegeOption = "FSCJ A.A. saves major tuition on the first 60 credits toward your 150-credit CPA target.",
                universityOption = "UNF B.B.A. in Accounting + M.Acc. unlocks Big 4 recruiting, corporate controllership, and $100k+ upside.",
                estimatedTime = "4 – 5 years",
            ),
        ),

        // 6. Public Safety
        CareerRoadmap(
            careerId = "unarmed_security",
            overview = "Monitors building access, patrols commercial properties, logs incident reports, and deters trespassing without firearms.",
            typicalEntryTimeline = "2 – 4 weeks",
            barriers = listOf(
                EntryBarrier("Florida Class D Licensing Check", "FDACS verifies fingerprints and disqualifies felony or violent misdemeanor records.", "Medium"),
                EntryBarrier("Night & Solo Shift Fatigue", "Many entry sites are overnight, weekend, or outdoor posts with limited break relief.", "Low"),
                EntryBarrier("Pay Ceiling", "Unarmed posts rarely outpace Jacksonville rent solo without advancing to supervisor, Armed G, or tech security.", "Medium"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "Florida Class D Security Officer License", issuer = "FL Dept. of Agriculture (FDACS)", isRequired = true,
                    estimatedCost = "$100 – $180 course + $45 fee", timeToEarn = "1 – 2 weeks",
                    courses = listOf(
                        CertificationCourse("40-Hour FL Class D Security Course", "Duval County Licensed Schools", "40 hrs (4–5 days)", "$100 – $180"),
                        CertificationCourse("First Aid / CPR / AED Add-On", "Red Cross / Local Center", "4 hrs", "$50 – $80"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.TRADE_OR_CERT,
                headline = "Quick state license only — skip college debt",
                rationale = "A 40-hour Class D class gets you hired quickly. Use low-activity desk shifts to study IT, Cybersecurity, or trade exams on the clock and level up fast.",
                collegeOption = "No college needed; study toward FSCJ IT/EMS/Fire programs if transitioning up.",
                universityOption = "Only worthwhile if pursuing federal law enforcement or Criminology/Law.",
                estimatedTime = "2 – 4 weeks",
            ),
        ),
        CareerRoadmap(
            careerId = "armed_security",
            overview = "Protects armored trucks, federal sites, financial hubs, or executive venues while carrying a licensed firearm.",
            typicalEntryTimeline = "1 – 2 months (Age 21+)",
            barriers = listOf(
                EntryBarrier("Age 21+ & Strict Firearms Check", "Federal firearm laws require age 21+, spotless criminal record, and zero domestic injunctions.", "High"),
                EntryBarrier("Liability & Use-of-Force Stress", "High legal responsibility when drawing or deploying a firearm in public emergencies.", "High"),
                EntryBarrier("Annual Requalification Cost", "Florida requires ongoing range qualifications and license renewals every 2 years.", "Low"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "FL Class D + Class G Statewide Firearm", issuer = "FL FDACS", isRequired = true,
                    estimatedCost = "$250 – $400 training + $112 fee", timeToEarn = "3 – 5 weeks",
                    courses = listOf(
                        CertificationCourse("28-Hour FL Class G Firearms & Range", "Licensed Jax Tactical Schools", "28 hrs (3 days)", "$175 – $295"),
                        CertificationCourse("40-Hour FL Class D Prerequisite", "Duval Security Academy", "40 hrs", "$100 – $180"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.TRADE_OR_CERT,
                headline = "State licenses only — military/police exp helps most",
                rationale = "Security firms do not require degrees for armed contracts. Prior military or FDLE academy credentials boost hourly rates far more than a classroom degree.",
                collegeOption = "Only pursue an A.S. in Criminal Justice if pivoting toward federal/municipal policing.",
                universityOption = "Not needed for armed security; consider only for FBI/DEA/Homeland Security paths.",
                estimatedTime = "1 – 2 months",
            ),
        ),
        CareerRoadmap(
            careerId = "dispatcher_911",
            overview = "Answers 911 emergency calls, coaches CPR/safety steps, and dispatches police, fire, and EMS crews in real time.",
            typicalEntryTimeline = "3 – 6 months",
            barriers = listOf(
                EntryBarrier("Intense Emotional Trauma Exposure", "Hearing life-or-death emergencies daily leads to high burnout and shift-work sleep strain.", "High"),
                EntryBarrier("Strict Background & Polygraph", "JSO/municipal centers conduct credit checks, polygraphs, drug tests, and typing exams.", "High"),
                EntryBarrier("Multi-Tasking Test Screen", "Applicants must pass timed typing (35–45+ WPM) and audio-recall simulations.", "Medium"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "FL 911 Public Safety Telecommunicator", issuer = "FL Dept. of Health", isRequired = true,
                    estimatedCost = "$50 exam (free w/ JSO hire)", timeToEarn = "3 – 6 months",
                    courses = listOf(
                        CertificationCourse("232-Hr Telecommunicator Academy", "JSO Paid Recruit / FSCJ", "6 – 12 wks", "Paid / Free w/ city hire"),
                        CertificationCourse("AHA CPR / EMD Emergency Protocol", "IAED / Red Cross", "24 hrs", "Employer provided"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.TRADE_OR_CERT,
                headline = "Paid city academy beats paying for college",
                rationale = "The City of Jacksonville hires, trains, and certifies dispatchers on salary with full pension benefits—zero college degree required.",
                collegeOption = "Only take FSCJ Criminal Justice courses if aiming for future law enforcement leadership.",
                universityOption = "Unnecessary for dispatching; helpful only for upper municipal administration.",
                estimatedTime = "3 – 6 months paid",
            ),
        ),
        CareerRoadmap(
            careerId = "emt_paramedic",
            overview = "Provides urgent life-support care, trauma stabilization, and ambulance transport during medical and accident emergencies.",
            typicalEntryTimeline = "4 – 6 months (EMT) / 18 mo (Paramedic)",
            barriers = listOf(
                EntryBarrier("NREMT Exam & Practicals", "Requires mastering airways, trauma assessment, pharmacology, and passing national board exams.", "Medium"),
                EntryBarrier("Physical Lift & Trauma Stress", "Lifting heavy patients down stairs plus repeated exposure to fatal crashes takes a physical/mental toll.", "High"),
                EntryBarrier("Clean Driving & Background", "Ambulance operators need clean MVRs and Level 2 criminal clearance.", "Medium"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "NREMT / Florida EMT-B License", issuer = "NREMT / FL Dept. of Health", isRequired = true,
                    estimatedCost = "$104 exam + $35 state", timeToEarn = "1 semester (4 mos)",
                    courses = listOf(
                        CertificationCourse("EMT Applied Technology Diploma", "FSCJ Fire & EMS Academy", "300 hrs (16 wks)", "$1,500 – $2,200 (aid eligible)"),
                        CertificationCourse("NREMT Cognitive Prep & Pocket Prep", "EMTprep / Paramedic Coach", "30 hrs", "$20 – $40/mo"),
                    ),
                ),
                CertificationRoadmap(
                    name = "Paramedic (NRP) Upgrade", issuer = "NREMT / FL DOH", isRequired = false,
                    estimatedCost = "$160 exam", timeToEarn = "12 – 15 mos post-EMT",
                    courses = listOf(
                        CertificationCourse("Paramedic Certificate Program", "FSCJ / First Coast Tech", "1,100 hrs", "$4,000 – $5,500"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.COMMUNITY_COLLEGE,
                headline = "FSCJ Academy certificate beats 4-year university",
                rationale = "Ambulance crews and fire departments require EMT/Paramedic licensure, not a bachelor's. Pair EMT with Firefighter standards at FSCJ for a strong JFRD pension career.",
                collegeOption = "FSCJ EMT + Paramedic A.S. (1.5–2 yrs) maximizes fire department promotion points.",
                universityOption = "Only needed if using EMS experience as pre-med/PA clinical hours.",
                estimatedTime = "4 – 18 months",
            ),
        ),
        CareerRoadmap(
            careerId = "firefighter",
            overview = "Responds to fires, rescues, hazmat incidents, and medical calls while maintaining apparatus and running community safety checks.",
            typicalEntryTimeline = "6 – 14 months",
            barriers = listOf(
                EntryBarrier("CPAT Physical Agility Test", "Timed weighted stair climbs, hose drags, dummy rescues, and ladder raises eliminate unprepared applicants.", "High"),
                EntryBarrier("Dual Cert Requirement (Fire + EMT)", "Florida agencies typically require both Firefighter II and active EMT/Paramedic licenses to hire.", "High"),
                EntryBarrier("Highly Competitive Hiring Lists", "Top pension departments (like JFRD) draw hundreds of applicants per opening cycle.", "High"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "Florida Firefighter I & II Cert", issuer = "FL State Fire College (BFST)", isRequired = true,
                    estimatedCost = "$2,500 – $4,000 (or sponsored)", timeToEarn = "4 – 6 months",
                    courses = listOf(
                        CertificationCourse("Firefighter Minimum Standards Academy", "FSCJ Fire Academy / JFRD", "492 hrs", "$2.8k – $4k (or paid sponsor)"),
                        CertificationCourse("CPAT Fitness Conditioning Prep", "Local Fire Dept / Gym Plan", "8 – 12 wks", "Free"),
                    ),
                ),
                CertificationRoadmap(
                    name = "Florida EMT-B / Paramedic", issuer = "NREMT / FL DOH", isRequired = true,
                    estimatedCost = "$104 – $160 exam", timeToEarn = "4 – 15 months",
                    courses = listOf(
                        CertificationCourse("EMT Applied Tech Diploma", "FSCJ EMS Program", "300 hrs", "$1.5k – $2.2k"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.TRADE_OR_CERT,
                headline = "Fire Academy + EMT crushes a university degree",
                rationale = "Getting Firefighter II + EMT/Paramedic makes you immediately hireable at JFRD with overtime and pension. Skip 4-year tuition unless later targeting Battalion Chief.",
                collegeOption = "FSCJ Fire Science A.S. (2 yrs) adds extra promotional exam points once hired.",
                universityOption = "Only needed late-career for Fire Chief / Emergency Management Director.",
                estimatedTime = "8 – 14 months",
            ),
        ),
        CareerRoadmap(
            careerId = "police_officer",
            overview = "Patrols neighborhoods, investigates crimes, responds to emergencies, writes legal reports, and enforces Florida statutes.",
            typicalEntryTimeline = "6 – 12 months (Age 19+ FL)",
            barriers = listOf(
                EntryBarrier("Intensive Background & Polygraph", "Drug history, driving citations, social media, credit, and personal references are deeply investigated.", "High"),
                EntryBarrier("Physical & Psychological Screening", "Must pass Florida CJSTC physical agility, medical exam, and psychological evaluation.", "High"),
                EntryBarrier("Risk, Liability & Shift Demands", "High public scrutiny, dangerous calls, court dates, and rotating weekend/night shifts.", "High"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "FL FDLE Law Enforcement Cert (SOCE)", issuer = "FDLE / CJSTC", isRequired = true,
                    estimatedCost = "Free w/ JSO sponsorship", timeToEarn = "6 months (770 hrs)",
                    courses = listOf(
                        CertificationCourse("Basic Law Enforcement Recruit Academy", "JSO Academy / FSCJ CJATC", "770 hrs (~6 mos)", "Paid salary if sponsored"),
                        CertificationCourse("Florida SOCE State Officer Exam Prep", "FDLE Textbooks / OfficerPrep", "30 hrs", "Free – $50"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.TRADE_OR_CERT,
                headline = "Paid agency sponsorship beats paying college tuition",
                rationale = "JSO sponsors recruits, pays a salary during the 6-month academy, and covers tuition. A degree helps later for promotions or federal agencies (FBI, DEA, Secret Service).",
                collegeOption = "FSCJ Criminal Justice A.S. grants modest salary incentives and helps if you're under 19.",
                universityOption = "UNF B.A. in Criminal Justice (4 yrs) is only essential for federal law enforcement tracks.",
                estimatedTime = "6 – 12 months",
            ),
        ),

        // 7. Education
        CareerRoadmap(
            careerId = "youth_tutor",
            overview = "Supports K–12 students with homework, reading fluency, math practice, and classroom small-group instruction.",
            typicalEntryTimeline = "1 – 4 weeks (Age 16+)",
            barriers = listOf(
                EntryBarrier("Background Screening", "Schools require Level 2 fingerprinting and clean records before working with minors.", "Medium"),
                EntryBarrier("Paraprofessional Exam (School Aide)", "Title I public school aides need 60 college credits OR a passing ParaPro score.", "Low"),
                EntryBarrier("Low Starter Pay & Summers Off", "Part-time school-year schedules make solo housing impossible without advancement.", "Medium"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "ETS ParaPro Assessment", issuer = "ETS / DCPS", isRequired = false,
                    estimatedCost = "$55 – $85 exam", timeToEarn = "1 – 3 weeks",
                    courses = listOf(
                        CertificationCourse("ParaPro Reading, Writing & Math Prep", "Khan Academy / Union Test Prep", "15 hrs", "Free"),
                        CertificationCourse("Classroom Aide Onboarding Modules", "Duval County Public Schools", "8 hrs", "Free w/ hire"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.COMMUNITY_COLLEGE,
                headline = "No degree to start; transfer if becoming a teacher",
                rationale = "High schoolers (16+) can tutor right away for valuable communication experience. Use it to test whether you enjoy teaching before investing in a 4-year Education degree.",
                collegeOption = "FSCJ A.A. (2 yrs) fulfills the 60-credit paraprofessional standard and sets up a cheap transfer.",
                universityOption = "UNF B.A.E. (4 yrs) is required once committed to becoming a full-time K–12 teacher.",
                estimatedTime = "1 – 4 weeks",
            ),
        ),
        CareerRoadmap(
            careerId = "childcare_specialist",
            overview = "Supervises infants, toddlers, and preschoolers in daycare or VPK centers with structured play, safety, and early literacy.",
            typicalEntryTimeline = "4 – 10 weeks",
            barriers = listOf(
                EntryBarrier("FL DCF 45-Hour Training Mandate", "Florida legally requires completing 45 hours of DCF training plus exams to keep full-time employment.", "Medium"),
                EntryBarrier("Background & Pediatric Safety", "Level 2 fingerprints, abuse registry checks, and pediatric CPR/First Aid are mandatory.", "Medium"),
                EntryBarrier("High Caregiver Burnout", "Constant noise, diaper/feeding duties, and modest wages drive high turnover in private centers.", "Medium"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "Florida DCF 45-Hour Childcare Cert", issuer = "FL Dept. of Children & Families", isRequired = true,
                    estimatedCost = "$45 – $60 exams", timeToEarn = "4 – 8 weeks",
                    courses = listOf(
                        CertificationCourse("DCF 40-Hr Introductory + 5-Hr Literacy", "DCF Online Child Care Portal", "45 hrs", "$50 – $80"),
                        CertificationCourse("Pediatric CPR & First Aid", "American Red Cross", "4 hrs", "$65 – $95"),
                    ),
                ),
                CertificationRoadmap(
                    name = "CDA (Child Development Associate)", issuer = "Council for Prof. Recognition", isRequired = false,
                    estimatedCost = "$425 (often grant-covered)", timeToEarn = "6 – 9 months",
                    courses = listOf(
                        CertificationCourse("Early Learning Coalition Scholarship Track", "ELC of Duval / FSCJ", "120 hrs", "Free w/ T.E.A.C.H. grant"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.TRADE_OR_CERT,
                headline = "Use DCF + ELC-funded CDA — skip big tuition debt",
                rationale = "Early childhood pay cannot justify heavy student loans. Florida's T.E.A.C.H. scholarships cover CDA and Early Childhood A.S. costs if you plan to become a center director.",
                collegeOption = "FSCJ Early Childhood A.S. (2 yrs, grant-assisted) qualifies you to direct licensed preschools.",
                universityOption = "Only worthwhile if transferring into certified K–5 Elementary Education.",
                estimatedTime = "1 – 2 months",
            ),
        ),
        CareerRoadmap(
            careerId = "k12_teacher",
            overview = "Plans lessons, teaches core or elective subjects, grades progress, and supports students inside K–12 schools.",
            typicalEntryTimeline = "4 years (or 1–2 yrs alt-cert w/ degree)",
            barriers = listOf(
                EntryBarrier("Bachelor's Degree Mandate", "Florida law requires a bachelor's degree from an accredited institution for full teaching certificates.", "High"),
                EntryBarrier("FTCE State Exams", "Must pass General Knowledge, Professional Education, and Subject Area state exams.", "Medium"),
                EntryBarrier("Workload Beyond Bell Hours", "Grading, parent calls, IEP documentation, and behavior management add unpaid evening hours.", "High"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "Florida Professional Educator Cert", issuer = "FL Dept. of Education (FLDOE)", isRequired = true,
                    estimatedCost = "$75/subject app + ~$400 exams", timeToEarn = "4 yrs (or 1–3 yrs Temp)",
                    courses = listOf(
                        CertificationCourse("Bachelor's in Education (+ Internship)", "UNF / JU / Florida 2+2", "4 yrs", "$24k – $30k in-state"),
                        CertificationCourse("FTCE Test Prep & Practice Exams", "240 Tutoring / FLDOE Guides", "40 hrs", "Free – $39/mo"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.UNIVERSITY,
                headline = "4-Year University is legally required",
                rationale = "You must hold a bachelor's degree to teach full-time in Florida. Start with 2 cheap years at FSCJ, then finish at UNF—or pair any bachelor's with DCPS Alternate Certification.",
                collegeOption = "FSCJ A.A. saves substantial tuition for the first 2 years before transferring.",
                universityOption = "UNF B.A.E. (4 yrs) gives direct classroom internships and immediate Professional Certification.",
                estimatedTime = "4 years (2+2 saves money)",
            ),
        ),
        CareerRoadmap(
            careerId = "school_counselor",
            overview = "Guides students on mental wellness, graduation tracking, college/career planning, and crisis intervention.",
            typicalEntryTimeline = "6 years (Bachelor's + Master's)",
            barriers = listOf(
                EntryBarrier("Master's Degree Requirement", "Florida requires a 48–60 credit Master's in School Counseling plus supervised clinical internships.", "High"),
                EntryBarrier("FTCE Guidance & Counseling Exam", "Must pass specialized state licensure exams before practicing solo in schools.", "Medium"),
                EntryBarrier("Large Student Caseloads", "High counselor-to-student ratios require balancing crisis response with scheduling logistics.", "Medium"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "FLDOE Guidance & Counseling PK–12", issuer = "FL Dept. of Education", isRequired = true,
                    estimatedCost = "$75 app + $150 FTCE exam", timeToEarn = "2 yrs grad school",
                    courses = listOf(
                        CertificationCourse("M.Ed. in School Counseling (CACREP)", "UNF / JU / FSU", "2 – 2.5 yrs (60 cr)", "$20k – $35k"),
                        CertificationCourse("FTCE Guidance PK–12 Prep", "240 Tutoring / Study.com", "30 hrs", "$39/mo"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.UNIVERSITY,
                headline = "University + Graduate School is mandatory",
                rationale = "School counseling strictly requires a graduate degree. Keep undergrad debt low with FSCJ -> UNF Psychology or Education, then target public-school tuition forgiveness programs.",
                collegeOption = "FSCJ A.A. (first 2 yrs) reduces undergrad loan burden before university transfer.",
                universityOption = "UNF B.S./B.A. + M.Ed. in School Counseling is the most affordable accredited path in NE Florida.",
                estimatedTime = "6 years total",
            ),
        ),

        // 8. Hospitality & Food
        CareerRoadmap(
            careerId = "line_cook",
            overview = "Prepares ingredients, operates grills/fryers/sautés, plates orders fast, and maintains sanitation inside busy restaurant kitchens.",
            typicalEntryTimeline = "1 – 2 weeks (Age 16+)",
            barriers = listOf(
                EntryBarrier("Physical & Heat Intensity", "Standing 8–10 hours beside hot flames with constant cuts/burns risks and rapid rush tickets.", "Medium"),
                EntryBarrier("Nights, Weekends & Holidays", "Peak restaurant revenue occurs when friends and family are off work.", "Medium"),
                EntryBarrier("Low Entry Pay Ceiling", "Staying a line cook rarely clears solo rent; growth demands moving to lead, Sous Chef, or hotel venues.", "Medium"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "Florida Food Handler Certificate", issuer = "DBPR Approved / ServSafe", isRequired = true,
                    estimatedCost = "$10 – $15", timeToEarn = "2 hours online",
                    courses = listOf(
                        CertificationCourse("ServSafe Food Handler Florida", "ServSafe / StateFoodSafety", "2 hrs", "$10 – $15"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.TRADE_OR_CERT,
                headline = "Paid kitchen experience beats culinary debt",
                rationale = "Never take big loans to be a line cook. Start in a clean scratch kitchen earning real wages and learn knife skills faster than most expensive culinary programs.",
                collegeOption = "FSCJ Culinary Arts A.S. (low cost) helps only if targeting luxury resorts or executive chef roles.",
                universityOption = "Not required for kitchen careers.",
                estimatedTime = "1 – 2 weeks",
            ),
        ),
        CareerRoadmap(
            careerId = "hotel_front_desk",
            overview = "Checks guests in and out, manages reservations, resolves complaints, and coordinates housekeeping at hotels and resorts.",
            typicalEntryTimeline = "1 – 3 weeks",
            barriers = listOf(
                EntryBarrier("Difficult Guest De-escalation", "Staying calm while handling overbookings, billing disputes, and tired travelers takes patience.", "Low"),
                EntryBarrier("Weekend / Night Audit Shifts", "24/7 hotel operations require entry hires to cover holidays, nights, and weekend peaks.", "Medium"),
                EntryBarrier("Limited Solo-Rent Pay at Entry", "Front desk wages are modest until advancing into Night Audit Lead, Sales, or Hotel Manager.", "Medium"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "AHLEI Certified Front Desk Rep", issuer = "AHLEI", isRequired = false,
                    estimatedCost = "$100 – $150 (often employer paid)", timeToEarn = "2 – 4 weeks",
                    courses = listOf(
                        CertificationCourse("Hospitality Customer Service & PMS Basics", "AHLEI / Employer Onboarding", "15 hrs", "Free w/ hotel chain"),
                        CertificationCourse("Property Mgmt Systems (Opera Basics)", "YouTube / LinkedIn Learning", "6 hrs", "Free w/ library card"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.TRADE_OR_CERT,
                headline = "Experience first; degree only for corporate GM",
                rationale = "Major hotel groups (Marriott, Hilton, Omni Amelia) promote front-desk stars internally. Only consider a Hospitality degree if aiming for multi-property Regional Director.",
                collegeOption = "FSCJ Hospitality & Tourism A.S. is affordable if you want formal revenue-mgmt credits.",
                universityOption = "University Hospitality B.S. (e.g., UCF Rosen) helps strictly for luxury resort executive tracks.",
                estimatedTime = "1 – 3 weeks",
            ),
        ),
        CareerRoadmap(
            careerId = "executive_chef",
            overview = "Designs menus, manages kitchen labor and food cost percentages, supervises cooks, and maintains health-code excellence.",
            typicalEntryTimeline = "3 – 6 years",
            barriers = listOf(
                EntryBarrier("Years of Kitchen Grind", "Earning credibility to lead a brigade almost always requires years on prep, grill, and sauté stations.", "High"),
                EntryBarrier("Financial & Inventory Discipline", "Chefs get fired for food waste and blown labor margins as fast as bad food.", "Medium"),
                EntryBarrier("50–65 Hour Weeks", "Peak holiday seasons and short-staffed shifts frequently push chefs past 50+ hours weekly.", "High"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "ServSafe Certified Food Manager", issuer = "National Restaurant Assoc.", isRequired = true,
                    estimatedCost = "$150 – $180 exam", timeToEarn = "1 – 2 weeks",
                    courses = listOf(
                        CertificationCourse("ServSafe Manager 8th Ed Prep", "ServSafe / StateFoodSafety", "12 hrs", "$120 – $180"),
                        CertificationCourse("Culinary Arts & Management", "FSCJ Culinary Institute", "2 yrs (optional)", "$6k – $8k in-state"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.COMMUNITY_COLLEGE,
                headline = "Work up + affordable FSCJ Culinary beats elite debt",
                rationale = "Avoid $70k+ private culinary institutes. Combine real kitchen promotions with ServSafe Manager and an affordable FSCJ Culinary A.S. if aiming for upscale Jax Beach resorts.",
                collegeOption = "FSCJ Culinary Management A.S. teaches food costing, purchasing, and baking at local prices.",
                universityOption = "Unnecessary; experience and menu P&L results dominate executive chef hiring.",
                estimatedTime = "3 – 5 years",
            ),
        ),
        CareerRoadmap(
            careerId = "event_manager",
            overview = "Coordinates weddings, concerts, sports hospitality, and corporate conferences—managing vendors, budgets, timelines, and live runs.",
            typicalEntryTimeline = "6 – 18 months",
            barriers = listOf(
                EntryBarrier("Portfolio of Executed Events", "Employers want proof you've managed real timelines, budgets, or vendor crises under pressure.", "Medium"),
                EntryBarrier("High-Pressure Live Days", "14-hour setup/teardown event days on weekends with zero room for missed deadlines.", "Medium"),
                EntryBarrier("Competitive Venue Hiring", "Stadium, resort, and corporate marketing roles receive hundreds of applicants per opening.", "Medium"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "CMP (Certified Meeting Professional)", issuer = "Events Industry Council", isRequired = false,
                    estimatedCost = "$475 exam (after 3 yrs exp)", timeToEarn = "3 – 6 months prep",
                    courses = listOf(
                        CertificationCourse("Event Planning & Project Basics", "Coursera / LinkedIn Learning", "20 hrs", "Free w/ library card"),
                        CertificationCourse("CMP Exam Prep Bootcamp", "EIC / MPI", "30 hrs", "$300 – $600"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.EITHER_PATH,
                headline = "Hands-on coordination beats theory; degree helps corporate",
                rationale = "Local venues and caterers hire coordinators who hustle and keep vendors calm. Corporate conference and stadium leadership positions often prefer a Marketing or Hospitality degree.",
                collegeOption = "FSCJ Hospitality or Marketing A.S. + part-time venue shifts builds a real portfolio cheaply.",
                universityOption = "UNF B.B.A. in Marketing/Management opens corporate sponsorships and hotel director tracks.",
                estimatedTime = "6 – 18 mo (Exp) or 4 yrs (BS)",
            ),
        ),

        // 9. Retail & Sales
        CareerRoadmap(
            careerId = "retail_youth",
            overview = "Assists shoppers, runs point-of-sale registers, restocks shelves, and keeps store aisles clean—ideal first part-time job.",
            typicalEntryTimeline = "1 – 2 weeks (Age 14+)",
            barriers = listOf(
                EntryBarrier("Florida Minor Hour Limits", "Ages 14–15 face strict school-week hour limits; ages 16–17 have late-night and 30-hr school caps.", "Low"),
                EntryBarrier("Standing & Peak Crowds", "Weekend rushes, impatient shoppers, and standing all shift test stamina early.", "Low"),
                EntryBarrier("Starter Wage Only", "Great for pocket money and resume basics, not sustainable for solo living costs.", "Medium"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "Retail Customer Service Basics", issuer = "NRF Rise Up (optional)", isRequired = false,
                    estimatedCost = "Free in school academies / $95", timeToEarn = "1 – 2 weeks",
                    courses = listOf(
                        CertificationCourse("Customer Service & Sales Fundamentals", "NRF Foundation / DCPS", "15 hrs", "Free in FL schools"),
                        CertificationCourse("Starter Resume & Interview Skills", "Jax Public Library Workshops", "4 hrs", "Free"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.TRADE_OR_CERT,
                headline = "Focus on graduating high school — stack skills next",
                rationale = "Zero college is needed for retail. Treat this strictly as a starter job while building real income skills (IT certs, trades, or college prep) for age 18+.",
                collegeOption = "Use teen savings/Bright Futures planning to target high-ROI FSCJ certs after graduation.",
                universityOption = "Only relevant after finishing high school if choosing a degree-gated career.",
                estimatedTime = "Immediate part-time",
            ),
        ),
        CareerRoadmap(
            careerId = "customer_support",
            overview = "Resolves customer orders, billing, account access, and troubleshooting tickets via phone, live chat, or email.",
            typicalEntryTimeline = "2 – 4 weeks",
            barriers = listOf(
                EntryBarrier("High Volume & Metrics", "Average handle time (AHT), CSAT surveys, and strict QA call scoring are tracked daily.", "Medium"),
                EntryBarrier("Typing & Quiet Remote Setup", "Remote support roles test typing speed (40+ WPM), home internet speed, and quiet workspace.", "Low"),
                EntryBarrier("Emotional Fatigue", "Handling frustrated callers repeatedly requires steady emotional boundaries.", "Medium"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "Zendesk / HubSpot Service Hub Cert", issuer = "HubSpot Academy / Zendesk", isRequired = false,
                    estimatedCost = "Free", timeToEarn = "1 – 2 weeks",
                    courses = listOf(
                        CertificationCourse("Customer Service Training & Software", "HubSpot Academy", "6 hrs", "Free"),
                        CertificationCourse("Effective Phone & Chat Support", "LinkedIn Learning via Jax Library", "5 hrs", "Free w/ library card"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.TRADE_OR_CERT,
                headline = "Free CRM certs outperform college tuition here",
                rationale = "Entry support jobs rarely require degrees. Combine reliability + HubSpot/Salesforce certs to pivot fast into SaaS Customer Success ($65k+) or B2B Sales.",
                collegeOption = "Only pursue FSCJ Business credits if aiming for Operations Management.",
                universityOption = "Unnecessary for customer support entry.",
                estimatedTime = "2 – 4 weeks",
            ),
        ),
        CareerRoadmap(
            careerId = "store_manager",
            overview = "Oversees daily retail store P&L, staff scheduling, hiring, loss prevention, merchandising, and district sales targets.",
            typicalEntryTimeline = "2 – 4 years",
            barriers = listOf(
                EntryBarrier("Leadership Track Record", "Chains rarely hire external managers without 2+ years supervising teams and holding keys.", "Medium"),
                EntryBarrier("Schedule & Labor Pressure", "Covering employee call-outs, inventory nights, and holiday blackouts pushes hours to 45–55/wk.", "High"),
                EntryBarrier("Shrink & Margin Accountability", "Direct ownership of theft losses, payroll budgets, and missed store revenue targets.", "Medium"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "Retail Management Certificate (RMC)", issuer = "WAFC / Retail Chains", isRequired = false,
                    estimatedCost = "Free w/ employer tuition", timeToEarn = "6 – 12 months",
                    courses = listOf(
                        CertificationCourse("Manager-in-Training (MIT) Leadership", "Publix / Target / Home Depot", "3 – 6 mos", "Paid on-job"),
                        CertificationCourse("Excel & Retail Inventory Analytics", "Coursera / Jax Library", "15 hrs", "Free w/ library card"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.EITHER_PATH,
                headline = "Internal promotion works fast; degree helps District+",
                rationale = "Great retailers (Publix, Aldi, Costco, Target) promote internal shift leads into $60k–$100k+ store managers without degrees. Corporate HQ or VP roles still favor Business B.A./B.B.A.",
                collegeOption = "FSCJ Business Administration A.S. strengthens budgeting and HR leadership credentials.",
                universityOption = "UNF B.B.A. helps if applying directly to corporate Retail Leadership Programs (TLP).",
                estimatedTime = "2 – 4 years",
            ),
        ),
        CareerRoadmap(
            careerId = "b2b_sales_rep",
            overview = "Prospects business buyers, runs product demos, manages CRM pipelines, and closes recurring software or commercial contracts.",
            typicalEntryTimeline = "2 – 6 months (SDR start)",
            barriers = listOf(
                EntryBarrier("High Rejection & Quota Stress", "Cold outreach produces dozens of 'no's daily and missed quarterly quotas risk job security.", "High"),
                EntryBarrier("Commission Income Variance", "Total pay ($62k–$120k+) depends heavily on pipeline consistency and territory quality.", "Medium"),
                EntryBarrier("Executive Communication Polish", "Closing larger deals requires sharp discovery questions, follow-up speed, and negotiation poise.", "Medium"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "Salesforce Sales Operations / CRM", issuer = "Salesforce Trailhead", isRequired = false,
                    estimatedCost = "Free", timeToEarn = "2 – 4 weeks",
                    courses = listOf(
                        CertificationCourse("Sales Representative Trailmix", "Salesforce Trailhead", "20 hrs", "Free"),
                        CertificationCourse("Inbound Sales Certification", "HubSpot Academy", "4 hrs", "Free"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.EITHER_PATH,
                headline = "Hustle + closed revenue beat diplomas every time",
                rationale = "Sales is the purest meritocracy in business. Start as an SDR with free CRM certs—top performers out-earn university grads fast, though some SaaS firms prefer a B.A. for Enterprise AE.",
                collegeOption = "Take quick communication/business classes only if pivoting out of retail/service.",
                universityOption = "A Business/Marketing B.B.A. simplifies landing top-tier tech/medical device sales academies.",
                estimatedTime = "2 – 6 months (SDR entry)",
            ),
        ),
    )
}
