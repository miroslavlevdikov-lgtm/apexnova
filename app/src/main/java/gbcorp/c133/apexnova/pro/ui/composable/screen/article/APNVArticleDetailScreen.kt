package gbcorp.c133.apexnova.pro.ui.composable.screen.article

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import gbcorp.c133.apexnova.pro.ui.composable.screen.home.ArticleData

data class FullArticle(
    val id: Int,
    val data: ArticleData,
    val content: String,
)

val fullArticles = listOf(
    FullArticle(
        id = 1,
        data = ArticleData(
            id = 1,
            title = "AI-Powered Infrastructure: The 2026 Playbook",
            subtitle = "How intelligent systems are redefining enterprise operations and uptime",
            imageUrl = "https://images.unsplash.com/photo-1677442135468-3dc00b3f2f20?w=800",
        ),
        content = """Artificial intelligence has crossed the threshold from experimental curiosity to mission-critical infrastructure component. In 2026, enterprises that haven't embedded AI into their operational stack are already falling behind.

The shift is most visible in infrastructure management. Predictive maintenance powered by machine learning now anticipates hardware failures days in advance, eliminating the reactive firefighting that once dominated IT operations. Self-healing networks automatically reroute traffic around degraded nodes without human intervention.

Key developments reshaping enterprise infrastructure:

Autonomous Capacity Planning — AI models analyse historical usage patterns, seasonal demand spikes, and planned business events to provision resources proactively. Overprovisioning waste has dropped by an average of 34% for enterprises that have adopted these systems.

Intelligent Incident Correlation — When multiple alerts fire simultaneously, AI correlates signals across monitoring systems to identify root causes in seconds rather than hours. Mean time to resolution has compressed dramatically across adopters.

Conversational Operations — Natural language interfaces let engineers query infrastructure state, trigger runbooks, and review change logs without context-switching between a dozen dashboards. This cognitive load reduction is proving as valuable as the automation itself.

Security-as-Code — AI continuously analyses infrastructure configurations against compliance policies, flagging drift before it becomes a vulnerability. Static security reviews are giving way to continuous posture management.

Energy Intelligence — Data centre power consumption is now optimised in real time by AI workload schedulers that balance performance against carbon footprint targets, satisfying both SLAs and sustainability commitments.

The organisations winning this transition share a common trait: they treat AI infrastructure investment as a platform, not a project. They build internal capability, invest in data quality, and instrument everything. Those who approach it as a one-time implementation find the benefits plateau quickly.""",
    ),
    FullArticle(
        id = 2,
        data = ArticleData(
            id = 2,
            title = "DevSecOps in Practice: Embedding Security from Day One",
            subtitle = "Integrating security controls into every phase of your development lifecycle",
            imageUrl = "https://images.unsplash.com/photo-1504639725590-34d0984388bd?w=800",
        ),
        content = """The security perimeter is dead. Organisations that still treat security as a final checkpoint before deployment are running a model that was obsolete years ago. DevSecOps isn't a tool — it's a cultural and structural transformation.

The fundamental premise: security belongs to every engineer, not just the security team. Every commit, every pull request, every infrastructure change is a security event. The DevSecOps model makes this visible and actionable.

Building a mature DevSecOps pipeline:

Shift-Left Testing — Static application security testing (SAST) runs on every commit, surfacing vulnerabilities before they reach a review queue. Developers receive findings in the same interface where they write code, collapsing the feedback loop from weeks to minutes.

Software Composition Analysis — Open source libraries represent the fastest-growing attack surface in enterprise software. Automated SCA tools catalogue every dependency and flag components with known CVEs, licence violations, or unusual maintenance patterns.

Infrastructure as Code Security — Terraform, Ansible, and Kubernetes manifests are code — and they carry the same risks. Policy-as-code frameworks like Open Policy Agent enforce security guardrails before infrastructure is provisioned, not after.

Runtime Protection — RASP and eBPF-based monitoring instruments running applications to detect and block attacks in real time without modifying source code. Production becomes observable at a level previously reserved for test environments.

Secrets Management — Hard-coded credentials remain among the most common root causes of data breaches. Automated secret scanning in pipelines, combined with vault-based injection at runtime, eliminates this entire class of vulnerability.

Metrics that matter: deployment frequency, change failure rate, mean time to recovery, and — critically — mean time to detect and contain security incidents. High-performing DevSecOps organisations show improvement across all five simultaneously.

The investment case is straightforward. The average cost of a data breach continues to climb. The cost of embedding security into the pipeline is a fraction of a single incident.""",
    ),
    FullArticle(
        id = 3,
        data = ArticleData(
            id = 3,
            title = "The Edge Computing Revolution",
            subtitle = "Processing closer to data sources is transforming enterprise performance",
            imageUrl = "https://images.unsplash.com/photo-1487058792275-0ad4aaf24ca7?w=800",
        ),
        content = """For two decades, the cloud promised that centralised computing would solve every problem. And for many workloads, it has. But a new category of requirements — real-time processing, bandwidth constraints, data sovereignty, and ultra-low latency — is driving compute back towards the data source.

Edge computing isn't a retreat from cloud. It's an extension of it. The most sophisticated enterprise architectures today distribute intelligence across a continuum: from sensors and devices at the far edge, through regional edge nodes, to centralised cloud for analytics and model training.

Where edge computing is creating decisive competitive advantage:

Manufacturing and Quality Control — Computer vision models running on edge hardware can inspect products at line speed and reject defects in milliseconds. Sending images to a central cloud for inference introduces latency that breaks the production flow.

Connected Vehicle Fleets — Decisions that affect vehicle safety cannot tolerate the round-trip latency to a cloud data centre. Edge inference handles local decisions; telemetry flows upstream for fleet analytics.

Retail and Hospitality — Personalisation engines at the edge deliver contextual experiences without transmitting sensitive customer behaviour data off-premises. Privacy compliance becomes architecturally simpler.

Energy and Utilities — Smart grid management requires real-time responses to grid imbalances. Edge compute at substations enables autonomous load balancing that would be impossible through centralised systems.

Healthcare — Medical imaging analysis and patient monitoring systems increasingly demand on-premises processing both for performance and for compliance with data residency regulations.

The engineering challenges are real: edge devices are constrained, heterogeneous, and physically distributed. Managing hundreds or thousands of edge nodes requires new approaches to deployment, updates, and observability.

The organisations that navigate these challenges successfully will own the performance advantage in their industries for the next decade.""",
    ),
)

@Composable
fun ArticleDetailScreen(
    articleId: Int,
    modifier: Modifier = Modifier,
) {
    val article = fullArticles.firstOrNull { it.id == articleId }

    if (article != null) {
        ArticleDetailContent(
            article = article,
            modifier = modifier,
        )
    }
}

@Composable
private fun ArticleDetailContent(
    article: FullArticle,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 24.dp),
    ) {
        item {
            AsyncImage(
                model = article.data.imageUrl,
                contentDescription = article.data.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp)
                    .clip(RoundedCornerShape(bottomStart = 28.dp, bottomEnd = 28.dp)),
                contentScale = ContentScale.Crop,
            )
        }

        item {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = article.data.title,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onBackground,
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = article.data.subtitle,
                    color = MaterialTheme.colorScheme.primary,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    lineHeight = 21.sp,
                )

                Spacer(modifier = Modifier.height(18.dp))

                HorizontalDivider(
                    color = MaterialTheme.colorScheme.outline,
                    thickness = 0.5.dp,
                )

                Spacer(modifier = Modifier.height(18.dp))

                Text(
                    text = article.content,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 15.sp,
                    lineHeight = 25.sp,
                )
            }
        }
    }
}
