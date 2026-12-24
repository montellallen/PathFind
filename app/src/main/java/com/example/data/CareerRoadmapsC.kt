package com.example.data

import com.example.model.CareerRoadmap
import com.example.model.CertificationCourse
import com.example.model.CertificationRoadmap
import com.example.model.EducationRecommendation
import com.example.model.EducationVerdict
import com.example.model.EntryBarrier

internal object CareerRoadmapsC {
    val entries: List<CareerRoadmap> = listOf(
        // 10. Construction
        CareerRoadmap(
            careerId = "construction_laborer",
            overview = "Prepares active job sites, moves lumber and concrete, operates hand tools, clears debris, and supports skilled trades crews.",
            typicalEntryTimeline = "1 – 2 weeks",
            barriers = listOf(
                EntryBarrier("Heavy Physical & Weather Toll", "Lifting 50–80 lbs in Florida heat, dust, and humidity requires strong stamina and hydration discipline.", "High"),
                EntryBarrier("Site Safety Hazards", "Scaffolding, heavy trucks, saws, and falls make OSHA safety awareness critical daily.", "High"),
                EntryBarrier("Early Starts & Reliable Ride", "Job sites move across Duval/St. Johns counties with 6:30–7:00 AM starts.", "Low"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "OSHA-10 Construction Safety Card", issuer = "OSHA / CareerSafe", isRequired = false,
                    estimatedCost = "$25 – $69", timeToEarn = "2 days (10 hrs)",
                    courses = listOf(
                        CertificationCourse("OSHA-10 Construction Online", "CareerSafe / OSHA.com", "10 hrs", "$25 – $69"),
                        CertificationCourse("NEFBA Builders Care Intro Workshop", "Northeast FL Builders Assoc.", "1 – 2 wks", "Free / Sponsored"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.TRADE_OR_CERT,
                headline = "Zero college — move quickly into a licensed trade",
                rationale = "General labor is an immediate paycheck, not a destination. Use it to observe electricians, carpenters, and equipment operators, then pivot into an apprenticeship within 6–12 months.",
                collegeOption = "Skip college initially; enroll in trade certs once you choose a specialty.",
                universityOption = "Only consider later for Construction Management or Civil Engineering.",
                estimatedTime = "1 – 2 weeks",
            ),
        ),
        CareerRoadmap(
            careerId = "carpenter_framer",
            overview = "Measures, cuts, frames, and installs structural wood/metal walls, trusses, trim, cabinetry, and concrete forms.",
            typicalEntryTimeline = "2 – 6 months (Helper) / 3 yrs (Lead)",
            barriers = listOf(
                EntryBarrier("Blueprint & Tape Math Precision", "Reading architectural scales, angles, and fractions accurately avoids costly scrap.", "Medium"),
                EntryBarrier("Own Hand Tools & Pouch", "Framers/trim carpenters supply nail bags, speed squares, hammers, and basic cordless tools ($300–$700).", "Low"),
                EntryBarrier("Height & Saw Injury Risk", "Roof framing, circular saws, and nail guns demand strict eye/fall protection every day.", "High"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "NCCER Carpentry Level 1", issuer = "NCCER", isRequired = false,
                    estimatedCost = "$100 – $300 (or sponsored)", timeToEarn = "3 – 6 months",
                    courses = listOf(
                        CertificationCourse("NEFBA Carpentry Apprenticeship", "NEFL Builders Assoc.", "2 – 4 yrs paid OJT", "Employer sponsored"),
                        CertificationCourse("OSHA-10 Construction Safety", "OSHA.com", "10 hrs", "$25 – $69"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.TRADE_OR_CERT,
                headline = "Apprenticeship + field hours crush college tuition",
                rationale = "Booming Northeast Florida housing rewards skilled trim and framing carpenters immediately. Learn on paid crews and later test for a FL General Contractor license.",
                collegeOption = "FSCJ Building Construction classes help only if transitioning into estimating or GC licensing.",
                universityOption = "Only needed if aiming for Architecture or Structural Engineering.",
                estimatedTime = "2 – 6 months to start",
            ),
        ),
        CareerRoadmap(
            careerId = "heavy_equipment_op",
            overview = "Operates excavators, bulldozers, loaders, pavers, and cranes for roadwork, site prep, port terminals, and commercial builds.",
            typicalEntryTimeline = "2 – 6 months",
            barriers = listOf(
                EntryBarrier("High Training / Crane Tuition", "Dedicated heavy-equipment schools cost $5k–$12k unless you enter via union apprenticeship.", "High"),
                EntryBarrier("Zero-Tolerance Safety Liability", "One wrong swing near underground gas lines, traffic, or ground crew can be fatal.", "High"),
                EntryBarrier("Seasonal / Weather Delays", "Rainy stretches can cut weekly hours on outdoor grading crews unless salaried.", "Low"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "NCCER Heavy Equipment / NCCCO Crane", issuer = "NCCER / NCCCO", isRequired = true,
                    estimatedCost = "$200 – $600 exams", timeToEarn = "2 – 6 months",
                    courses = listOf(
                        CertificationCourse("IUOE Local 673 Operating Engineers", "IUOE Training Center Jax", "3 – 4 yrs paid OJT", "Free union tuition"),
                        CertificationCourse("Heavy Equipment Operator Prep", "WIOA / FL Technical Schools", "6 – 12 wks", "Grant eligible"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.TRADE_OR_CERT,
                headline = "Union seat-time beats university classrooms",
                rationale = "You cannot learn excavator grading or crane rigging in a lecture hall. Union apprenticeships or employer-trained operator tracks reach $70k–$100k+ debt-free.",
                collegeOption = "No college needed; prioritize CDL Class A alongside operator certs to move equipment.",
                universityOption = "Unnecessary for equipment operation.",
                estimatedTime = "2 – 6 months",
            ),
        ),
        CareerRoadmap(
            careerId = "construction_estimator",
            overview = "Reads architectural blueprints, calculates material/labor quantities, bids commercial projects, and tracks job budgets.",
            typicalEntryTimeline = "2 – 4 years",
            barriers = listOf(
                EntryBarrier("Dual Fluency (Field + Spreadsheets)", "Best estimators combine real blueprint/trade knowledge with sharp Excel and takeoff software.", "High"),
                EntryBarrier("High-Stakes Bid Accuracy", "Underbidding a commercial concrete or electrical package can cost a contractor six figures.", "High"),
                EntryBarrier("Degree Preferences at Large GCs", "Top commercial builders frequently request Construction Management degrees for PM tracks.", "Medium"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "CAPM or OSHA-30 Construction", issuer = "PMI / OSHA", isRequired = false,
                    estimatedCost = "$159 (OSHA-30) / $225 (CAPM)", timeToEarn = "1 – 2 months",
                    courses = listOf(
                        CertificationCourse("Blueprint Reading & Cost Estimating", "UNF / Coursera (Columbia Univ.)", "30 hrs", "Free to audit"),
                        CertificationCourse("OSHA-30 Construction Outreach", "OSHA.com / CareerSafe", "30 hrs", "$159 – $189"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.EITHER_PATH,
                headline = "University opens big GCs; field trades work too",
                rationale = "Former foremen who learn Excel/Bluebeam transition cleanly into $80k+ estimating. For large national contractors (Haskell, Stellar in Jax), a Construction Management B.S. accelerates promotion.",
                collegeOption = "FSCJ Building Construction A.S. (2 yrs) pairs great with hands-on trade experience.",
                universityOption = "UNF B.S. in Building Construction (4 yrs) feeds straight into Jax commercial PM/Estimating roles.",
                estimatedTime = "2 yrs (AS + Field) or 4 yrs (BS)",
            ),
        ),

        // 11. Creative & Media
        CareerRoadmap(
            careerId = "social_media_coord",
            overview = "Shoots short-form video, schedules posts, writes captions, engages comments, and tracks analytics for local brands or agencies.",
            typicalEntryTimeline = "1 – 4 months (Age 16+)",
            barriers = listOf(
                EntryBarrier("Proven Engagement Portfolio", "Employers look past resumes straight to live accounts or sample Reels showing real reach and hooks.", "Medium"),
                EntryBarrier("Always-On Content Pace", "Trending audio cycles and constant posting require fast editing and comfort facing the camera.", "Low"),
                EntryBarrier("Freelance vs. Salaried Income", "Many early gigs are part-time contractor roles without benefits or steady monthly pay.", "Medium"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "Meta Social Media Marketing Cert", issuer = "Meta / Coursera", isRequired = false,
                    estimatedCost = "Free via Jax Library / $49/mo", timeToEarn = "2 – 4 months",
                    courses = listOf(
                        CertificationCourse("Meta Blueprint Social Media Courses", "Meta Blueprint", "15 hrs", "Free"),
                        CertificationCourse("HubSpot Social Media Marketing Cert", "HubSpot Academy", "5 hrs", "Free"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.TRADE_OR_CERT,
                headline = "Live portfolio results beat a 4-year diploma",
                rationale = "No brand cares about grades if you can grow real audience attention and conversions. Save tuition and invest time building 3 case studies for local Jacksonville businesses.",
                collegeOption = "Only take FSCJ Digital Media courses if you want structured camera/editing studio gear.",
                universityOption = "UNF Communications/Marketing B.S. helps mainly for big corporate Brand Director tracks.",
                estimatedTime = "1 – 4 months",
            ),
        ),
        CareerRoadmap(
            careerId = "graphic_designer",
            overview = "Designs brand identities, social graphics, print layouts, packaging, and digital ad assets using Illustrator, Photoshop, and Figma.",
            typicalEntryTimeline = "6 – 12 months",
            barriers = listOf(
                EntryBarrier("Portfolio Quality Gate", "Hiring managers spend under 60 seconds reviewing a portfolio; weak typography or spacing ends interviews.", "High"),
                EntryBarrier("Subjective Feedback & Revisions", "Managing picky clients, tight deadlines, and rapid creative pivots takes emotional resilience.", "Medium"),
                EntryBarrier("AI Tool Disruption", "Routine template work is automated; designers must excel at brand strategy, art direction, and polish.", "Medium"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "Adobe Certified Professional (PS / AI)", issuer = "Adobe", isRequired = false,
                    estimatedCost = "$100 – $150 exam", timeToEarn = "2 – 4 months",
                    courses = listOf(
                        CertificationCourse("Graphic Design Specialization", "Coursera (CalArts)", "25 hrs", "Free to audit"),
                        CertificationCourse("Photoshop & Illustrator Essentials", "Bring Your Own Laptop / Jax Library", "20 hrs", "Free w/ library card"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.EITHER_PATH,
                headline = "Portfolio rules all; college helps build critique discipline",
                rationale = "Studios hire the strongest visual portfolio—whether self-taught or degreed. A low-cost A.S. or B.F.A. mainly accelerates typography critique and agency networking.",
                collegeOption = "FSCJ Graphic Design / Digital Media A.S. (2 yrs) offers Adobe labs at community college prices.",
                universityOption = "UNF B.F.A. in Graphic Design (4 yrs) builds deeper art-direction polish and agency internships.",
                estimatedTime = "6 – 12 mo (Self) or 2–4 yrs",
            ),
        ),
        CareerRoadmap(
            careerId = "video_producer",
            overview = "Plans shoots, operates cameras and lighting, edits footage, mixes audio, and grades color for YouTube, ads, and corporate media.",
            typicalEntryTimeline = "6 – 15 months",
            barriers = listOf(
                EntryBarrier("Demo Reel Quality", "A punchy 60-second showreel of crisp audio, pacing, and lighting is mandatory before getting callbacks.", "High"),
                EntryBarrier("Gear & Software Costs", "Capable laptops, storage drives, mics, and lenses add up if freelancing ($1,500+ starter kit).", "Medium"),
                EntryBarrier("Irregular Production Hours", "Event shoots and tight client turnarounds often spill into weekends and late nights.", "Medium"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "DaVinci Resolve / Premiere Pro Cert", issuer = "Blackmagic Design / Adobe", isRequired = false,
                    estimatedCost = "Free (Resolve) / $120 (Adobe)", timeToEarn = "1 – 3 months",
                    courses = listOf(
                        CertificationCourse("Official DaVinci Resolve Training", "Blackmagic Design", "25 hrs + exam", "Free"),
                        CertificationCourse("Video Editing & Storytelling Fundamentals", "LinkedIn Learning via Jax Library", "18 hrs", "Free w/ library card"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.TRADE_OR_CERT,
                headline = "Hands-on reel & free software beat film school debt",
                rationale = "Avoid expensive private film degrees. DaVinci Resolve is free, YouTube teaches cinema craft daily, and local church/sports/agency shoots build a paid reel fast.",
                collegeOption = "FSCJ Digital Media A.S. (2 yrs) gives cheap access to studio lighting, cameras, and editing bays.",
                universityOption = "Only useful for broadcast journalism or big-studio agency networks.",
                estimatedTime = "6 – 15 months",
            ),
        ),
        CareerRoadmap(
            careerId = "ux_ui_designer",
            overview = "Researches user needs, maps app flows, builds interactive Figma prototypes, and crafts accessible digital product interfaces.",
            typicalEntryTimeline = "6 – 15 months",
            barriers = listOf(
                EntryBarrier("Case-Study Portfolio Bar", "Employers expect 3 deep case studies explaining user research, iterations, and measurable impact—not just pretty screens.", "High"),
                EntryBarrier("Crowded Junior Market", "Bootcamp grads flood entry UX postings; standing out requires real usability testing and product thinking.", "High"),
                EntryBarrier("Cross-Team Handoff Skills", "Must speak developer constraints (design systems, responsive states, accessibility contrast).", "Medium"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "Google UX Design Professional", issuer = "Google / Coursera", isRequired = false,
                    estimatedCost = "Free via Jax Library / $49/mo", timeToEarn = "4 – 7 months",
                    courses = listOf(
                        CertificationCourse("Foundations, Wireframes & UX Research", "Coursera (Google)", "7 courses · ~150 hrs", "Free w/ Jax Library"),
                        CertificationCourse("Figma Design Systems & Prototyping", "Figma Official Learn", "20 hrs", "Free"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.EITHER_PATH,
                headline = "Case studies get you hired; HCI/Design BS helps big tech",
                rationale = "Tech startups hire strong Figma portfolios regardless of degree. Large banks and healthcare systems in Jax often still like a B.S. in Design, CS, or Psychology alongside UX certs.",
                collegeOption = "FSCJ Digital Media A.S. + Google UX Cert is the lowest-cost structured launchpad.",
                universityOption = "UNF Graphic Design / CS / Psychology B.S. gives research rigor and enterprise internships.",
                estimatedTime = "6 – 15 mo (Portfolio) or 4 yrs",
            ),
        ),

        // 12. Legal & Gov
        CareerRoadmap(
            careerId = "court_clerk",
            overview = "Processes legal filings, maintains court dockets, assists judges/attorneys with records, and serves citizens at clerk counters.",
            typicalEntryTimeline = "1 – 3 months",
            barriers = listOf(
                EntryBarrier("Strict Background & Accuracy", "Government courts run deep background checks and demand zero typos on legal timestamps/dockets.", "Medium"),
                EntryBarrier("Government Hiring Timeline", "Public-sector applications often move slowly (4–10 weeks from posting to start date).", "Low"),
                EntryBarrier("Difficult Public Counters", "Dealing calmly with stressed citizens facing tickets, evictions, or family court dates.", "Low"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "Typing & Legal Records Proficiency", issuer = "Clerk of Courts / NACM", isRequired = false,
                    estimatedCost = "Free", timeToEarn = "2 – 4 weeks",
                    courses = listOf(
                        CertificationCourse("Legal Terminology & Court Filing Basics", "LinkedIn Learning via Jax Library", "10 hrs", "Free w/ library card"),
                        CertificationCourse("Fast Accurate Data Entry & Typing", "TypingClub / Excel Basics", "10 hrs", "Free"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.TRADE_OR_CERT,
                headline = "No degree required — strong city benefits & ladder",
                rationale = "Start straight from high school with accurate typing and poise. Once inside Duval County government, you gain pension credits and an inside track to Paralegal or Clerk Lead.",
                collegeOption = "Pair work with FSCJ Paralegal Studies A.S. to jump toward $55k–$74k law firm roles.",
                universityOption = "Only needed if deciding to pursue Law School (J.D.).",
                estimatedTime = "1 – 3 months",
            ),
        ),
        CareerRoadmap(
            careerId = "paralegal",
            overview = "Drafts legal motions, conducts case research, organizes discovery files, interviews witnesses, and supports trial attorneys.",
            typicalEntryTimeline = "1 – 2 years",
            barriers = listOf(
                EntryBarrier("Writing & Detail Perfection", "Missed filing deadlines or sloppy citations can jeopardize active court cases.", "High"),
                EntryBarrier("Preferred Paralegal Credential", "Law firms increasingly screen for ABA-approved A.S. degrees or formal paralegal certificates.", "Medium"),
                EntryBarrier("Billable-Hour & Trial Deadlines", "Litigation boutiques expect calm urgency during active hearings and document dumps.", "Medium"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "NALA Certified Paralegal (CP)", issuer = "NALA", isRequired = false,
                    estimatedCost = "$250 exam (Knowledge + Skills)", timeToEarn = "2 – 4 months prep",
                    courses = listOf(
                        CertificationCourse("Paralegal Studies A.S. Degree", "FSCJ Paralegal Program", "2 yrs", "$6k – $8k in-state"),
                        CertificationCourse("NALA CP Exam Study Guide & Prep", "NALA / NALA Campus", "40 hrs", "$120 – $299"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.COMMUNITY_COLLEGE,
                headline = "2-Year FSCJ Paralegal A.S. is the sweet spot",
                rationale = "Law firms value practical Florida procedure training over 4-year theory. An A.S. gets you hired years earlier—and works great as a test run before ever paying for Law School.",
                collegeOption = "FSCJ Paralegal Studies A.S. (2 yrs) prepares you directly for Jax litigation and corporate teams.",
                universityOption = "Only pursue a 4-year B.A. if you know you plan to apply to Law School (J.D.).",
                estimatedTime = "2 years",
            ),
        ),
        CareerRoadmap(
            careerId = "code_inspector",
            overview = "Inspects residential/commercial construction for electrical, plumbing, structural, and fire-code compliance for city safety.",
            typicalEntryTimeline = "2 – 5 years (Trade Exp + Exam)",
            barriers = listOf(
                EntryBarrier("Prior Trade Experience Required", "Florida DBPR licensing typically requires 4–5 years of hands-on construction/trade field experience.", "High"),
                EntryBarrier("Strict State Code Exams", "Must master Florida Building Code volumes and pass ICC / DBPR licensing exams.", "Medium"),
                EntryBarrier("Contractor Friction", "Delivering failed-inspection notices requires firm integrity and calm diplomacy on job sites.", "Low"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "FL Standard Building Inspector (DBPR)", issuer = "FL DBPR / ICC", isRequired = true,
                    estimatedCost = "$135 – $250 per exam", timeToEarn = "3 – 6 months prep",
                    courses = listOf(
                        CertificationCourse("ICC Residential/Commercial Inspector Prep", "International Code Council", "35 hrs", "$199 – $399"),
                        CertificationCourse("FL Building Code Core Training", "Florida Building Code Online / BOAF", "16 hrs", "Free – $150"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.TRADE_OR_CERT,
                headline = "Licensed trade background beats a college degree",
                rationale = "Inspectors are hired from experienced electricians, plumbers, and builders who want predictable hours, lower wear-and-tear on their bodies, and a City of Jacksonville pension.",
                collegeOption = "An A.S. in Building Construction can shorten Florida's required field-experience years.",
                universityOption = "Only helpful if targeting Chief Building Official or Structural Engineering.",
                estimatedTime = "Trade exp + 3–6 mo exams",
            ),
        ),
        CareerRoadmap(
            careerId = "compliance_analyst",
            overview = "Audits internal policies, AML financial alerts, privacy laws, and regulatory controls for banks, insurers, and state agencies.",
            typicalEntryTimeline = "2 – 4 years",
            barriers = listOf(
                EntryBarrier("Degree & Background Screening", "Large Jax financial firms (Citi, FIS, Merrill) strongly favor B.S. degrees plus spotless backgrounds.", "High"),
                EntryBarrier("Dense Regulatory Reading", "Requires patient attention to legal wording, audit trails, and zero shortcuts in reporting.", "Medium"),
                EntryBarrier("Domain Credential Expectations", "Moving above entry AML/KYC review typically requires CAMS or regulatory certs.", "Medium"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "CAMS (Anti-Money Laundering)", issuer = "ACAMS", isRequired = false,
                    estimatedCost = "$1,695+ (often employer paid)", timeToEarn = "3 – 6 months",
                    courses = listOf(
                        CertificationCourse("Regulatory Compliance Specialization", "Coursera (Univ. of Penn)", "20 hrs", "Free to audit"),
                        CertificationCourse("ACAMS Official Study Package", "ACAMS", "50 hrs", "Employer sponsored"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.UNIVERSITY,
                headline = "4-Year University unlocks top Jax FinTech compliance",
                rationale = "Entry AML alerts sometimes take banking experience alone, but corporate Compliance Officer and $90k+ analyst roles strongly prefer a bachelor's in Business, Finance, or Pre-Law.",
                collegeOption = "FSCJ A.A. saves tuition on your first 2 years before transferring to UNF.",
                universityOption = "UNF B.B.A./B.A. (4 yrs) feeds straight into Citi, FIS, and State of Florida compliance teams.",
                estimatedTime = "4 years (or 2+2 transfer)",
            ),
        ),

        // 13. Aviation & Maritime
        CareerRoadmap(
            careerId = "ramp_agent",
            overview = "Loads aircraft baggage, marshals jets to gates, operates tugs/belt loaders, and turns flights safely on active airport ramps.",
            typicalEntryTimeline = "3 – 6 weeks",
            barriers = listOf(
                EntryBarrier("10-Year Federal Background (SIDA)", "FAA/TSA airport badge clearance checks 10 years of criminal and employment history strictly.", "High"),
                EntryBarrier("Jet Noise, Heat & Early Shifts", "Tarmac temperatures exceed 110°F in summer; 4 AM launches and outdoor storm holds are standard.", "Medium"),
                EntryBarrier("Heavy Lifting & Time Pressure", "Lifting 50–70 lb bags quickly inside cramped cargo holds under strict airline turnaround clocks.", "Medium"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "Airport SIDA Badge + Ramp Safety", issuer = "TSA / JAA / Airline", isRequired = true,
                    estimatedCost = "Free w/ hire", timeToEarn = "2 – 4 weeks",
                    courses = listOf(
                        CertificationCourse("Airline Ramp & Ground Safety Training", "Hiring Airline / Contractor", "40 – 80 hrs", "Paid training"),
                        CertificationCourse("Driver Safety & AOA Movement", "Jacksonville Aviation Authority", "4 hrs", "Employer provided"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.TRADE_OR_CERT,
                headline = "No degree — use airport access to launch A&P or Dispatch",
                rationale = "Ramp agents earn flight perks and get inside aviation quickly. Use off-shift hours to study for FAA A&P Mechanic or Aircraft Dispatcher licensing ($72k–$110k+).",
                collegeOption = "FSCJ Aviation Center at Cecil Airport is minutes away for upgrading into A&P licensing.",
                universityOption = "Only needed if aiming to fly professionally as an airline pilot or airport executive.",
                estimatedTime = "3 – 6 weeks",
            ),
        ),
        CareerRoadmap(
            careerId = "marine_tech",
            overview = "Troubleshoots and services outboard/inboard boat engines, marine electrical wiring, fiberglass systems, and navigation electronics.",
            typicalEntryTimeline = "6 – 12 months",
            barriers = listOf(
                EntryBarrier("Saltwater Corrosion & Tight Bilges", "Working cramped inside hot boat hulls and fighting rusted bolts takes patience and flexibility.", "Medium"),
                EntryBarrier("Starter Marine Tool Cost", "Technicians gradually invest in specialty sockets, multimeters, and diagnostic gear ($1k+).", "Low"),
                EntryBarrier("Boat Season Bottlenecks", "Spring–summer Florida boating surges create heavy overtime; winter slows slightly at smaller shops.", "Low"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "ABYC Marine Systems / Electrical Cert", issuer = "ABYC", isRequired = false,
                    estimatedCost = "$395 – $550", timeToEarn = "2 – 4 months",
                    courses = listOf(
                        CertificationCourse("Marine Service Technology Program", "FSCJ / Technical Centers", "9 – 12 mos", "$3.5k – $5k (aid eligible)"),
                        CertificationCourse("ABYC Marine Electrical Fundamentals", "ABYC Online / BoatUS", "25 hrs", "$150 – $400"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.TRADE_OR_CERT,
                headline = "Hands-on marine certs beat any university degree",
                rationale = "Jacksonville's coast, marinas, and Mayport shipyards constantly lack certified marine diagnosticians. Manufacturer certs (Yamaha, Mercury, ABYC) drive pay directly.",
                collegeOption = "FSCJ Maritime/Mechanical labs provide real engine rigs and direct dealership placement.",
                universityOption = "Unnecessary unless pursuing Naval Architecture / Marine Engineering.",
                estimatedTime = "6 – 12 months",
            ),
        ),
        CareerRoadmap(
            careerId = "aircraft_mechanic",
            overview = "Inspects, repairs, and certifies jet turbines, avionics, landing gear, and airframes under strict FAA airworthiness rules.",
            typicalEntryTimeline = "18 – 24 months",
            barriers = listOf(
                EntryBarrier("FAA A&P License Mandate", "Requires 18–24 mos at an FAA Part 147 school (or 30 mos military/OJT) plus oral, written, and practical tests.", "High"),
                EntryBarrier("Zero-Error Safety Accountability", "Every signed logbook puts your license and lives on the line; federal drug testing is strict.", "High"),
                EntryBarrier("Night / Hangar Shift Schedules", "Entry airline and MRO technicians at Cecil Airport often start on night shifts.", "Medium"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "FAA Airframe & Powerplant (A&P) Cert", issuer = "FAA", isRequired = true,
                    estimatedCost = "$1,200 – $1,800 exams/DME", timeToEarn = "18 – 24 months",
                    courses = listOf(
                        CertificationCourse("Aviation Maintenance Tech (Part 147)", "FSCJ Cecil Airport Center", "21 mos", "$7k – $9.5k (aid eligible)"),
                        CertificationCourse("Prepware General/Airframe/Powerplant", "ASA Prepware App", "60 hrs", "$10 – $50"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.COMMUNITY_COLLEGE,
                headline = "FSCJ Cecil Airport A&P beats 4-year tuition",
                rationale = "Major airlines (Delta, United, UPS) and Jax aerospace firms hire A&P license holders straight into $75k–$115k+ tracks with zero need for a 4-year bachelor's.",
                collegeOption = "FSCJ's FAA-approved A&P program at Cecil Airport is one of Florida's best ROI pathways.",
                universityOption = "Only consider Embry-Riddle / B.S. if aiming for Aerospace Engineering or airline ops management.",
                estimatedTime = "18 – 24 months",
            ),
        ),
        CareerRoadmap(
            careerId = "air_traffic_controller",
            overview = "Separates and guides commercial, cargo, and military aircraft through airport towers and radar sectors safely.",
            typicalEntryTimeline = "12 – 24 months (Apply under age 31)",
            barriers = listOf(
                EntryBarrier("Strict Federal Age Cutoff (31)", "FAA requires applicants to apply before turning 31 (with narrow exceptions for retired military).", "High"),
                EntryBarrier("ATSA Exam & Medical/Psych Clear", "Only top scorers advance past cognitive radar tests, Class II medical, and federal security screening.", "High"),
                EntryBarrier("High-Stakes Academy Washout", "FAA Academy in Oklahoma City requires passing timed live simulations; extreme stress is daily.", "High"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "FAA Control Tower Operator (CTO) / CPC", issuer = "FAA Academy", isRequired = true,
                    estimatedCost = "Paid by FAA (federal salary)", timeToEarn = "4 mo Academy + 1–3 yrs OJT",
                    courses = listOf(
                        CertificationCourse("FAA Basic & Tower/En-Route Academy", "FAA Academy (OKC)", "3 – 5 mos", "Paid by FAA"),
                        CertificationCourse("ATSA Test Prep (Spatial/Memory)", "JobTestPrep / ATCPrep", "25 hrs", "$50 – $90"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.EITHER_PATH,
                headline = "No degree required for Off-The-Street FAA bids!",
                rationale = "Surprisingly, the FAA accepts 3 years of full-time work experience OR a bachelor's (or combo). Focus on crushing the ATSA test and applying before age 31; Jacksonville hosts a major ARTCC center.",
                collegeOption = "FSCJ Aviation A.S. helps combine work credits and aviation basics cleanly.",
                universityOption = "CTI Aviation bachelor's programs (e.g., Embry-Riddle) give deep prep but aren't strictly required.",
                estimatedTime = "1 – 2 yrs to clear Academy",
            ),
        ),

        // 14. Energy & Science
        CareerRoadmap(
            careerId = "solar_installer",
            overview = "Mounts rooftop/ground solar racking, runs DC/AC conduit, connects inverters, and tests clean-energy generation arrays.",
            typicalEntryTimeline = "2 – 8 weeks",
            barriers = listOf(
                EntryBarrier("Extreme Rooftop Heat & Heights", "Hauling 45-lb panels up steep shingle roofs in Florida sun demands balance and fall-arrest discipline.", "High"),
                EntryBarrier("Electrical Shock Safety", "Working around high-voltage DC arrays requires lockout/tagout mastery and insulated gear.", "Medium"),
                EntryBarrier("Policy / Financing Swings", "Residential solar sales fluctuate with interest rates and utility incentives.", "Low"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "NABCEP PV Associate", issuer = "NABCEP", isRequired = false,
                    estimatedCost = "$150 exam", timeToEarn = "4 – 8 weeks",
                    courses = listOf(
                        CertificationCourse("Solar Energy Basics & PV Systems", "SEI / Coursera (Univ. at Buffalo)", "35 hrs", "Free to audit"),
                        CertificationCourse("OSHA-10 Construction Fall Protection", "OSHA.com", "10 hrs", "$25 – $69"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.TRADE_OR_CERT,
                headline = "Certs + electrical apprenticeship beat college",
                rationale = "Solar installation requires zero degree. Pair rooftop experience with NABCEP and an electrical apprenticeship to unlock $75k+ commercial solar lead or design jobs.",
                collegeOption = "Skip tuition upfront; add FSCJ Electrical classes if pivoting to Journeyman Electrician.",
                universityOption = "Only needed if pursuing Electrical/Renewable Engineering.",
                estimatedTime = "2 – 8 weeks",
            ),
        ),
        CareerRoadmap(
            careerId = "lab_technician",
            overview = "Runs chemical, biological, or manufacturing quality-control tests, calibrates instruments, and logs compliant lab records.",
            typicalEntryTimeline = "1 – 2 years",
            barriers = listOf(
                EntryBarrier("Strict Protocol Precision", "Tiny pipetting errors or sloppy lab notebooks invalidate FDA/ISO quality batches.", "Medium"),
                EntryBarrier("Degree/A.S. Filtering", "Biotech, pharma, and clinical labs in Jacksonville rarely hire without science lab coursework.", "Medium"),
                EntryBarrier("Exposure & Standing", "Working safely around solvents, biologics, and fume hoods for long bench shifts.", "Low"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "GMP / Biotechnology Lab Cert", issuer = "Biotechnician Asst (BACE) / ASCP", isRequired = false,
                    estimatedCost = "$150 – $240 exam", timeToEarn = "1 – 2 semesters",
                    courses = listOf(
                        CertificationCourse("Biotechnology A.S. / Lab Certificate", "FSCJ Biotechnology Lab", "1 – 2 yrs", "$4k – $7k in-state"),
                        CertificationCourse("Good Manufacturing Practices (GMP)", "Coursera / FDA Free Modules", "12 hrs", "Free"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.COMMUNITY_COLLEGE,
                headline = "2-year A.S. wins for lab tech; BS for Research Scientist",
                rationale = "An FSCJ Biotechnology or Chemical Tech A.S. puts you straight at the bench for $48k–$64k+. Only pursue a 4-year Chemistry/Biology B.S. if targeting R&D or grad school.",
                collegeOption = "FSCJ Biotechnology A.S. gives extensive hands-on lab instrumentation hours cheaply.",
                universityOption = "UNF B.S. in Chemistry or Biology opens Senior Scientist and Medical Lab Scientist pay.",
                estimatedTime = "1 – 2 years (AS)",
            ),
        ),
        CareerRoadmap(
            careerId = "water_treatment_op",
            overview = "Monitors pumping plants, runs chemical dosing, tests drinking water safety, and keeps municipal wastewater systems compliant.",
            typicalEntryTimeline = "3 – 12 months",
            barriers = listOf(
                EntryBarrier("FL DEP Licensing Math Exams", "Must pass Florida DEP Class C water/wastewater exams covering flow rates, volume, and chemical dosing.", "Medium"),
                EntryBarrier("24/7 Rotating Utility Shifts", "Plants never close—trainees often cover nights, weekends, and hurricane emergency readiness.", "Medium"),
                EntryBarrier("Required On-Job Hours", "Upgrading from Class C to B and A (chief operator) requires years of documented plant hours.", "Low"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "FL DEP Water/Wastewater Class C", issuer = "FL Dept. of Environmental Protection", isRequired = true,
                    estimatedCost = "$100 – $150 exam + app", timeToEarn = "3 – 12 months",
                    courses = listOf(
                        CertificationCourse("Sacramento State Water Operator Course", "CSUS Office of Water Programs", "90 hrs self-paced", "$150 – $200"),
                        CertificationCourse("JEA Paid Water Trainee Apprenticeship", "JEA Jacksonville", "12 – 24 mos", "Paid salary"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.TRADE_OR_CERT,
                headline = "Paid utility trainee + DEP license beats college",
                rationale = "Essential public utility jobs at JEA provide recession-proof pay, pension, and storm security—no bachelor's required. Just pass the state licensing math.",
                collegeOption = "Take basic algebra refreshers or FSCJ Environmental Tech only if needed to pass Class C.",
                universityOption = "Only needed if becoming a licensed Environmental Engineer.",
                estimatedTime = "3 – 12 months",
            ),
        ),
        CareerRoadmap(
            careerId = "utility_lineman",
            overview = "Climbs poles, operates bucket trucks, strings high-voltage power lines, and restores electrical grids during major Florida storms.",
            typicalEntryTimeline = "4 – 9 months (Prep) / 4 yrs (Journeyman)",
            barriers = listOf(
                EntryBarrier("Extreme Danger & High Voltage", "Live 13kV+ lines, heights, lightning, and exhausted hurricane shifts make safety absolute.", "High"),
                EntryBarrier("CDL Class A + Climbing School", "JEA and contractors heavily prioritize applicants who already hold CDL-A and line-school certs.", "High"),
                EntryBarrier("Brutal Physical Demands", "Climbing 40-ft poles with heavy hooks and working 16-hr hurricane restoration shifts.", "High"),
            ),
            certifications = listOf(
                CertificationRoadmap(
                    name = "CDL Class A + Electrical Lineworker Cert", issuer = "FLHSMV / Line School", isRequired = true,
                    estimatedCost = "$4k – $15k (grants/WIOA avail.)", timeToEarn = "4 – 6 months",
                    courses = listOf(
                        CertificationCourse("Pre-Apprentice Lineworker Program", "NFCC / FSCJ Partner / SLTC", "15 wks", "$4k – $15k (compare aid)"),
                        CertificationCourse("OSHA-10 ET&D / Pole-Top Rescue", "Line School / Utility Sponsor", "10 – 16 hrs", "Included in program"),
                    ),
                ),
            ),
            educationVerdict = EducationVerdict(
                recommendation = EducationRecommendation.TRADE_OR_CERT,
                headline = "Line school + CDL beats every 4-year degree on pay",
                rationale = "Utility linemen routinely clear $100k–$150k+ with Florida storm overtime and JEA benefits—far outpacing average bachelor's grads with a fraction of the time in school.",
                collegeOption = "Skip traditional degrees; focus strictly on CDL-A + lineworker climbing credentials.",
                universityOption = "Unnecessary unless aiming for Electrical Power Grid Engineering.",
                estimatedTime = "4 – 9 months to start",
            ),
        ),
    )
}
