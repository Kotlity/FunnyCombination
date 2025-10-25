package com.funnycombination.view.privacypolicy.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PrivacyPolicyContent(modifier: Modifier = Modifier) {

    val scroll = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxWidth()
            .verticalScroll(scroll)
            .padding(16.dp)
    ) {

        val text = """
            We respect your privacy and are committed to protecting it. This document explains what data we collect and how we use it.
            
            - Data Collection and Use
            We collect minimal information necessary to operate and improve the app, such as basic analytics (e.g., session counts and crash reports). We do not collect personally identifiable information without your consent.
            
            - Data Sharing
            We do not sell or share your data with third parties, except as required by law or to provide core app functionality (e.g., crash reporting services).
            
            - Security
            We use reasonable safeguards to protect your data from unauthorized access, disclosure, or misuse.
            
            - Children
            This app is not intended for children under the age where parental consent is required by local law.
            
            - Changes
            We may update this policy from time to time. Continued use of the app after changes take effect constitutes acceptance of the revised policy.
            
            - Contact
            If you have questions or concerns about this policy, please contact us at support@example.com.
        """.trimIndent()

        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}