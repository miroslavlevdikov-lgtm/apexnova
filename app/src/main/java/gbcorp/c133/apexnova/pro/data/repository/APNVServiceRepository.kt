package gbcorp.c133.apexnova.pro.data.repository

import gbcorp.c133.apexnova.pro.data.model.ServiceModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import java.time.LocalTime

class APNVServiceRepository {
    private val services: List<ServiceModel> = listOf(
        ServiceModel(
            id = 1,
            name = "Apex Digital Strategy",
            description = "A comprehensive overhaul of your technology roadmap. We evaluate your current stack, pinpoint structural gaps, and craft a precise digital transformation blueprint that drives measurable enterprise growth.",
            category = "Strategy",
            price = 5200.00,
            availableTime = listOf(
                LocalTime.of(9, 0), LocalTime.of(11, 30),
                LocalTime.of(14, 0), LocalTime.of(16, 30),
            ),
            imageUrl = "https://images.unsplash.com/photo-1552664730-d307ca884978?w=800",
        ),
        ServiceModel(
            id = 2,
            name = "ThreatGuard Security Audit",
            description = "An in-depth probe of your security posture. We surface hidden vulnerabilities, quantify exposure risks, and deliver a prioritised remediation plan to fortify your defences against evolving threats.",
            category = "Security",
            price = 3800.00,
            availableTime = listOf(
                LocalTime.of(9, 0), LocalTime.of(10, 30),
                LocalTime.of(13, 30), LocalTime.of(15, 30),
            ),
            imageUrl = "https://images.unsplash.com/photo-1614064641938-3bbee52942c7?w=800",
        ),
        ServiceModel(
            id = 3,
            name = "Cloudshift Migration Suite",
            description = "End-to-end migration of on-premises workloads to cloud platforms. We manage planning, execution, and post-launch tuning to guarantee zero data loss and maximum performance gains.",
            category = "Cloud",
            price = 8500.00,
            availableTime = listOf(
                LocalTime.of(9, 0), LocalTime.of(11, 0),
                LocalTime.of(14, 0), LocalTime.of(16, 0),
            ),
            imageUrl = "https://images.unsplash.com/photo-1451187580459-43490279c0fa?w=800",
        ),
        ServiceModel(
            id = 4,
            name = "ProcessVelocity Optimisation",
            description = "Data-driven elimination of operational drag. We map every workflow, isolate friction points, and deploy targeted automation that cuts costs and accelerates delivery without disrupting live operations.",
            category = "Efficiency",
            price = 4800.00,
            availableTime = listOf(
                LocalTime.of(10, 0), LocalTime.of(12, 0),
                LocalTime.of(14, 30), LocalTime.of(16, 30),
            ),
            imageUrl = "https://images.unsplash.com/photo-1460925895917-afdab827c52f?w=800",
        ),
        ServiceModel(
            id = 5,
            name = "SystemBridge Integration",
            description = "Seamlessly connect siloed platforms with modern API architectures. From middleware design to real-time data sync, we build a unified technology fabric across your entire organisation.",
            category = "Integration",
            price = 7200.00,
            availableTime = listOf(
                LocalTime.of(9, 0), LocalTime.of(11, 0),
                LocalTime.of(13, 30), LocalTime.of(15, 30),
            ),
            imageUrl = "https://images.unsplash.com/photo-1558494949-ef010cbdcc31?w=800",
        ),
        ServiceModel(
            id = 6,
            name = "DataPulse Business Intelligence",
            description = "Convert raw enterprise data into decisive intelligence. We engineer analytics pipelines, build executive dashboards, and upskill your team to make confident data-driven decisions every day.",
            category = "Analytics",
            price = 6500.00,
            availableTime = listOf(
                LocalTime.of(9, 0), LocalTime.of(11, 0),
                LocalTime.of(14, 0), LocalTime.of(16, 0),
            ),
            imageUrl = "https://images.unsplash.com/photo-1551288049-bebda4e38f71?w=800",
        ),
        ServiceModel(
            id = 7,
            name = "CoreShield IT Management",
            description = "Always-on monitoring and proactive management of your critical infrastructure. Rapid incident response and continuous optimisation keep systems at peak performance around the clock.",
            category = "Infrastructure",
            price = 3200.00,
            availableTime = listOf(
                LocalTime.of(8, 0), LocalTime.of(10, 0),
                LocalTime.of(13, 0), LocalTime.of(15, 0),
                LocalTime.of(17, 0),
            ),
            imageUrl = "https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=800",
        ),
        ServiceModel(
            id = 8,
            name = "RegulaPath Compliance",
            description = "Navigate complex regulatory landscapes with total confidence. GDPR, ISO 27001, and SOC 2 consulting plus hands-on implementation to ensure your operations meet every legal and industry obligation.",
            category = "Compliance",
            price = 4200.00,
            availableTime = listOf(
                LocalTime.of(9, 0), LocalTime.of(11, 0),
                LocalTime.of(14, 0), LocalTime.of(16, 0),
            ),
            imageUrl = "https://images.unsplash.com/photo-1554224155-8d04cb21cd6c?w=800",
        ),
    )

    fun observeAll(): Flow<List<ServiceModel>> {
        return flowOf(services)
    }

    fun observeById(id: Int): Flow<ServiceModel?> {
        val service = services.firstOrNull { service -> service.id == id }
        return flowOf(service)
    }

    fun getById(id: Int): ServiceModel? {
        return services.firstOrNull { service -> service.id == id }
    }
}
