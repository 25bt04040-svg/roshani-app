package net.roshani.app.model

data class SoftwareItem(
    val id: String = "",
    val name: String = "",
    val category: String = "",
    val description: String = "",
    val highlights: List<String> = emptyList(),
    val iconName: String = "Build"
)

data class ConsultancyService(
    val id: String = "",
    val title: String = "",
    val shortDesc: String = "",
    val detailedDesc: String = "",
    val keyFeatures: List<String> = emptyList(),
    val iconName: String = ""
)

data class Course(
    val id: String = "",
    val title: String = "",
    val category: String = "",
    val duration: String = "",
    val mode: String = "",
    val level: String = "",
    val description: String = "",
    val toolsCovered: List<String> = emptyList(),
    val syllabusTopics: List<String> = emptyList()
)

data class Leader(
    val name: String = "",
    val role: String = "",
    val bio: String = "",
    val achievements: String = ""
)

data class Testimonial(
    val studentName: String = "",
    val courseOrService: String = "",
    val review: String = "",
    val rating: Float = 5.0f
)

data class FaqItem(
    val id: String = "",
    val question: String = "",
    val answer: String = "",
    val category: String = "General"
)

object RoshaniData {
    val companyName = "Roshani Technologies Pvt. Ltd."
    val tagline = "Shaping Tomorrow Through Precision Design & Engineering"
    val address = "Technology Park Roshani, near Karelibaug Water Tank, Vadodara, Gujarat, India"
    val primaryPhone = "+91 94087 88205"
    val secondaryPhone = "+91 93758 05150"
    val email = "roshani@roshani.net"
    val websiteUrl = "https://roshani.net/"

    val stats = listOf(
        "1988" to "Driving Innovation Since",
        "10,000+" to "Students & Engineers Trained",
        "100%" to "Licensed CAD/BIM Distribution",
        "MSME 2025" to "Best Entrepreneur Award Winner"
    )

    val leadership = listOf(
        Leader(
            name = "Dipak O Shah",
            role = "Founder",
            bio = "Driving innovation since 1988 across CAD, CAM, CAE, BIM, and AR/VR technologies.",
            achievements = "36+ Years of Industry Leadership & Visionary Guidance"
        ),
        Leader(
            name = "Jagruti D Shah",
            role = "Director",
            bio = "Pioneer in engineering institute management and community building.",
            achievements = "Winner of MSME's Best Entrepreneur Award (Women) 2025–26"
        ),
        Leader(
            name = "Nachiket D Shah",
            role = "CEO, BIM Consultant & Product Designer",
            bio = "Leading technological advancement since 2024. Expert in BIM implementation & parametric product design.",
            achievements = "Trained ~10,000 Students; Founder of Roshni Technology Foundation"
        ),
        Leader(
            name = "Ujala D Shah",
            role = "Technical Director",
            bio = "Mechanical Engineer & CAE Specialist focusing on structural analysis and rapid prototyping.",
            achievements = "GATE AIR 82 | Master's in Rapid Prototyping"
        )
    )

    val softwareCatalog = listOf(
        SoftwareItem(
            id = "sw_autocad",
            name = "AutoCAD",
            category = "Drafting & 2D/3D Design",
            description = "Industry standard for 2D drafting, drawing generation, and architectural layout customization.",
            highlights = listOf("2D Drafting & Annotation", "Custom Toolsets", "Standardized Documentation")
        ),
        SoftwareItem(
            id = "sw_revit",
            name = "Autodesk Revit",
            category = "AEC & BIM Solutions",
            description = "Multidisciplinary BIM platform for Architecture, Structure, and MEP design coordination.",
            highlights = listOf("3D Parametric Modeling", "Clash Detection", "Construction Documentation")
        ),
        SoftwareItem(
            id = "sw_solidworks",
            name = "SOLIDWORKS",
            category = "Mechanical 3D CAD",
            description = "Intuitive 3D mechanical design, sheet metal, mold design, and assembly simulation.",
            highlights = listOf("Parametric Part Modeling", "Assembly Design", "Sheet Metal & Weldments")
        ),
        SoftwareItem(
            id = "sw_catia",
            name = "CATIA",
            category = "Advanced Product Design",
            description = "High-end surface modeling and aerospace/automotive component engineering suite.",
            highlights = listOf("Class-A Surfacing", "Generative Shape Design", "Complex Assemblies")
        ),
        SoftwareItem(
            id = "sw_ansys",
            name = "ANSYS",
            category = "CAE & Simulation",
            description = "Finite Element Analysis (FEA) and Computational Fluid Dynamics (CFD) simulation.",
            highlights = listOf("Structural & Thermal FEA", "CFD Analysis", "Design Optimization")
        ),
        SoftwareItem(
            id = "sw_mastercam",
            name = "Mastercam",
            category = "CAM & Manufacturing",
            description = "Computer-Aided Manufacturing tool for CNC milling, turning, and multi-axis machining.",
            highlights = listOf("2D/3D Toolpathing", "Multi-Axis Milling", "G-Code Generation")
        ),
        SoftwareItem(
            id = "sw_tekla",
            name = "Tekla Structures",
            category = "Structural BIM",
            description = "Constructible 3D steel and concrete structural detailing software.",
            highlights = listOf("Steel Detailing", "Precast Concrete", "BIM Interoperability")
        ),
        SoftwareItem(
            id = "sw_rhino",
            name = "Rhino & Grasshopper",
            category = "Computational & Parametric",
            description = "Freeform 3D NURBS modeling with algorithmic visual scripting in Grasshopper.",
            highlights = listOf("Algorithmic Design", "Organic Architecture", "Generative Scripting")
        )
    )

    val consultancyServices = listOf(
        ConsultancyService(
            id = "cs_arch",
            title = "Architectural Design & Planning",
            shortDesc = "Conceptual layout, space planning, 3D visualization, and sanction drawings.",
            detailedDesc = "Comprehensive architectural solutions from master planning to 3D architectural rendering and detailed layout documentation.",
            keyFeatures = listOf("Master Planning", "Spatial Optimization", "3D Photo-Realistic Renders", "Working Drawings"),
            iconName = "HomeWork"
        ),
        ConsultancyService(
            id = "cs_int",
            title = "Interior Design & Detailing",
            shortDesc = "Ergonomic space utilization, interior working drawings, and 3D walkthroughs.",
            detailedDesc = "Transforming interior spaces with precise material specifications, custom furniture detailing, and immersive 3D walkthroughs.",
            keyFeatures = listOf("Material Specification", "Custom Furniture Drawings", "Lighting & Ceiling Layouts", "Virtual Walkthroughs"),
            iconName = "FormatPaint"
        ),
        ConsultancyService(
            id = "cs_str",
            title = "Structural Engineering",
            shortDesc = "Structural modeling, FEA analysis, concrete & steel fabrication design.",
            detailedDesc = "Ensuring structural stability and code compliance through advanced FEM modeling, load distribution analysis, and rebar detailing.",
            keyFeatures = listOf("RCC & Steel Design", "FEA Structural Analysis", "Bar Bending Schedules", "Fabrication Drawings"),
            iconName = "Architecture"
        ),
        ConsultancyService(
            id = "cs_bim",
            title = "BIM Consultancy & Management",
            shortDesc = "Multidisciplinary 3D coordination, clash detection, and LOD 100-500 modeling.",
            detailedDesc = "End-to-end Building Information Modeling implementation across architectural, structural, and MEP disciplines.",
            keyFeatures = listOf("Clash Detection & Resolution", "LOD 300/400/500 Models", "4D Scheduling & 5D Costing", "COBie Data Management"),
            iconName = "Layers"
        ),
        ConsultancyService(
            id = "cs_prod",
            title = "Product Design & Development",
            shortDesc = "Component modeling, rapid prototyping, reverse engineering, and enclosure design.",
            detailedDesc = "From conceptual napkin sketch to manufacturing-ready 3D CAD, DFMA analysis, and rapid 3D printing prototyping.",
            keyFeatures = listOf("DFMA (Design for Mfg)", "3D Scanning & Reverse Eng", "Rapid Prototyping", "Mold & Die Design"),
            iconName = "PrecisionManufacturing"
        ),
        ConsultancyService(
            id = "cs_draft",
            title = "CAD Drafting & Standardization",
            shortDesc = "Conversion of legacy paper blueprints to intelligent 2D/3D CAD formats.",
            detailedDesc = "Standardizing corporate drawing archives, layer management, title block customization, and paper-to-CAD vectorization.",
            keyFeatures = listOf("Paper-to-CAD Vectorization", "ISO/ANSI Standard Compliance", "Layer & Style Standardization", "As-Built Drawings"),
            iconName = "Draft"
        )
    )

    val courses = listOf(
        Course(
            id = "c_mech_master",
            title = "Mechanical CAD/CAM Professional Masterclass",
            category = "Mechanical CAD/CAM",
            duration = "3 Months (120 Hours)",
            mode = "Classroom & Online",
            level = "Beginner to Advanced",
            description = "Master parametric 3D modeling, surfacing, assembly design, and CNC toolpath programming using CATIA, SOLIDWORKS, and Mastercam.",
            toolsCovered = listOf("SOLIDWORKS", "CATIA V5", "Mastercam", "AutoCAD"),
            syllabusTopics = listOf(
                "Fundamentals of Engineering Graphics & GD&T",
                "Parametric Part & Sheet Metal Design",
                "Advanced Surface Modeling & Complex Assemblies",
                "2.5D & 3D CNC Milling & Turning Toolpaths"
            )
        ),
        Course(
            id = "c_bim_master",
            title = "BIM Architectural & Structural Specialist",
            category = "AEC & BIM",
            duration = "3 Months (100 Hours)",
            mode = "Classroom & Online",
            level = "Professional",
            description = "Comprehensive BIM training covering Revit Architecture, Revit Structure, Navisworks clash coordination, and Tekla detailing.",
            toolsCovered = listOf("Autodesk Revit", "Navisworks", "Tekla Structures", "AutoCAD"),
            syllabusTopics = listOf(
                "Architectural & Structural Parametric Modeling",
                "Family Creation & Dynamic Parameters",
                "Clash Detection & Coordination Matrix in Navisworks",
                "Construction Documentation & Quantity Takeoffs"
            )
        ),
        Course(
            id = "c_cae_ansys",
            title = "Finite Element Analysis (FEA) with ANSYS",
            category = "Simulation & CAE",
            duration = "2 Months (60 Hours)",
            mode = "Classroom & Online",
            level = "Intermediate to Advanced",
            description = "Deep dive into static structural analysis, modal dynamics, thermal simulation, and meshing techniques in ANSYS Workbench.",
            toolsCovered = listOf("ANSYS Workbench", "SpaceClaim", "SOLIDWORKS Simulation"),
            syllabusTopics = listOf(
                "Geometry Cleanup & Advanced Meshing Strategies",
                "Linear & Non-Linear Static Structural FEA",
                "Modal, Harmonic, and Transient Dynamic Analysis",
                "Steady-State & Transient Thermal Simulations"
            )
        ),
        Course(
            id = "c_computational_rhino",
            title = "Parametric Architecture with Rhino & Grasshopper",
            category = "Digital Tech",
            duration = "6 Weeks (45 Hours)",
            mode = "Online & Hybrid",
            level = "Intermediate",
            description = "Explore generative algorithms, complex surface panelling, and computational geometry creation for modern architecture.",
            toolsCovered = listOf("Rhinoceros 3D", "Grasshopper", "V-Ray"),
            syllabusTopics = listOf(
                "NURBS Geometry & Mathematical Curves",
                "Algorithmic Visual Scripting Data Trees",
                "Facade Panelling & Dynamic Form Finding",
                "3D Printing & Laser Cutting Fabrication Prep"
            )
        ),
        Course(
            id = "c_plant_piping",
            title = "Plant 3D & Electrical CAD Engineering",
            category = "Plant & E&I",
            duration = "2 Months (80 Hours)",
            mode = "Classroom & Online",
            level = "Professional",
            description = "Design industrial plants, piping layouts, P&ID diagrams, and electrical schematics using Plant 3D and EPLAN/AutoCAD Electrical.",
            toolsCovered = listOf("AutoCAD Plant 3D", "AutoCAD Electrical", "EPLAN"),
            syllabusTopics = listOf(
                "P&ID Creation & Equipment Layout",
                "Piping Routing, Specs & Isometric Generation",
                "Single Line Diagrams & Control Panel Wiring",
                "BOM & Cable Schedule Automation"
            )
        )
    )

    val testimonials = listOf(
        Testimonial(
            studentName = "Rahul Patel",
            courseOrService = "Mechanical CAD Masterclass",
            review = "Roshani Technologies provided hands-on exposure to SOLIDWORKS and CATIA. The trainers are industry veterans who explained complex surfacing and GD&T seamlessly!"
        ),
        Testimonial(
            studentName = "Priya Sharma",
            courseOrService = "BIM Consultancy & Training",
            review = "The Revit and Navisworks course transformed my career. Within 2 months of completion, I secured a BIM Coordinator position in Vadodara."
        ),
        Testimonial(
            studentName = "Amit Desai",
            courseOrService = "ANSYS Simulation Course",
            review = "Excellent practical guidance on FEA meshing and dynamic structural stress analysis. Highly recommend Roshani for engineering software training!"
        )
    )

    val faqs = listOf(
        FaqItem(
            id = "faq_1",
            question = "Does Roshani Technologies provide genuine licensed software distribution?",
            answer = "Yes! Roshani Technologies Pvt. Ltd. is an official distributor across India for leading CAD, BIM, CAM, and CAE software tools. We assist with licensing, deployment, technical support, and setup."
        ),
        FaqItem(
            id = "faq_2",
            question = "Are the training courses available in online mode?",
            answer = "Yes, all our major engineering courses are offered in both live interactive online batches and hands-on classroom sessions at our Technology Park in Vadodara."
        ),
        FaqItem(
            id = "faq_3",
            question = "What background is required to enroll in CAD/BIM courses?",
            answer = "Our courses cater to diploma/degree students in Mechanical, Civil, Electrical, Architectural, and Production Engineering, as well as working professionals looking to upskill."
        ),
        FaqItem(
            id = "faq_4",
            question = "Do you provide engineering consultancy for corporate projects?",
            answer = "Absolutely. We offer full-spectrum consultancy in Architectural Planning, Interior Detailing, Structural FEA, BIM Coordination, Product Design, and CAD Standardization."
        )
    )
}
