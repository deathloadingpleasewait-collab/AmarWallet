package com.example.amarwallet

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Orange = Color(0xFFFF5A1F)
private val DeepOrange = Color(0xFFE93C16)
private val Pale = Color(0xFFFFF2EC)
private val Ink = Color(0xFF292929)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { WalletApp() } }
    }
}

@Composable
fun WalletApp() {
    var balanceVisible by remember { mutableStateOf(true) }
    var selected by remember { mutableStateOf("হোম") }
    var dialogService by remember { mutableStateOf<String?>(null) }
    var amount by remember { mutableStateOf("100") }
    var phone by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("এটি শুধু ডেমো। কোনো আসল টাকা লেনদেন হয় না।") }

    Scaffold(
        containerColor = Color(0xFFFFFBF9),
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                listOf("হোম", "লেনদেন", "সাপোর্ট", "আমার অ্যাকাউন্ট").forEachIndexed { i, item ->
                    val icon = when(i) {
                        0 -> Icons.Default.Home
                        1 -> Icons.Default.History
                        2 -> Icons.Default.SupportAgent
                        else -> Icons.Default.Person
                    }
                    NavigationBarItem(
                        selected = selected == item,
                        onClick = { selected = item },
                        icon = { Icon(icon, contentDescription = item) },
                        label = { Text(item, fontSize = 10.sp) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Orange, selectedTextColor = Orange,
                            indicatorColor = Pale
                        )
                    )
                }
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            item {
                Box(
                    modifier = Modifier.fillMaxWidth()
                        .background(Orange, RoundedCornerShape(bottomStart = 30.dp, bottomEnd = 30.dp))
                        .padding(horizontal = 20.dp, vertical = 22.dp)
                ) {
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.AccountBalanceWallet, null, tint = Color.White, modifier = Modifier.size(38.dp))
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text("আমার ওয়ালেট", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.ExtraBold)
                                Text("ডেমো মোবাইল ওয়ালেট", color = Color.White.copy(alpha = .9f), fontSize = 12.sp)
                            }
                            Icon(Icons.Default.NotificationsNone, null, tint = Color.White)
                        }
                        Spacer(Modifier.height(22.dp))
                        Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(22.dp)) {
                            Column(Modifier.fillMaxWidth().padding(18.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text("আমার ব্যালেন্স", color = Ink.copy(alpha = .7f), modifier = Modifier.weight(1f))
                                    Icon(
                                        if (balanceVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                                        contentDescription = "ব্যালেন্স দেখান",
                                        tint = Orange,
                                        modifier = Modifier.clickable { balanceVisible = !balanceVisible }
                                    )
                                }
                                Spacer(Modifier.height(5.dp))
                                Text(if (balanceVisible) "৳ ১,২৫০.০০" else "৳ ••••••", color = DeepOrange, fontSize = 31.sp, fontWeight = FontWeight.Bold)
                                Text("শুধুমাত্র নমুনা ব্যালেন্স", color = Color.Gray, fontSize = 11.sp)
                            }
                        }
                        Spacer(Modifier.height(10.dp))
                        Text("⚠ ডেমো অ্যাপ — আসল টাকা নেই", color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 12.sp)
                    }
                }
            }
            if (selected == "হোম") {
                item {
                    Column(Modifier.padding(horizontal = 14.dp, vertical = 16.dp)) {
                        val services = listOf(
                            Triple("সেন্ড মানি", Icons.Default.Send, "সেন্ড মানি"),
                            Triple("ক্যাশ আউট", Icons.Default.Payments, "ক্যাশ আউট"),
                            Triple("মোবাইল রিচার্জ", Icons.Default.PhoneAndroid, "মোবাইল রিচার্জ"),
                            Triple("বিল পেমেন্ট", Icons.Default.ReceiptLong, "বিল পেমেন্ট"),
                            Triple("অ্যাড মানি", Icons.Default.AddCard, "অ্যাড মানি"),
                            Triple("আরও সেবা", Icons.Default.GridView, "আরও সেবা")
                        )
                        services.chunked(3).forEach { rowServices ->
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                rowServices.forEach { (label, icon, service) ->
                                    Card(
                                        modifier = Modifier.weight(1f).padding(bottom = 8.dp)
                                            .height(112.dp).clickable { dialogService = service },
                                        colors = CardDefaults.cardColors(containerColor = Color.White),
                                        shape = RoundedCornerShape(18.dp),
                                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                                    ) {
                                        Column(Modifier.fillMaxSize().padding(8.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                                            Icon(icon, null, tint = Orange, modifier = Modifier.size(31.dp))
                                            Spacer(Modifier.height(8.dp))
                                            Text(label, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, textAlign = TextAlign.Center, color = Ink)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp),
                        colors = CardDefaults.cardColors(containerColor = Pale),
                        shape = RoundedCornerShape(18.dp)
                    ) {
                        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.VerifiedUser, null, tint = Orange, modifier = Modifier.size(34.dp))
                            Spacer(Modifier.width(12.dp))
                            Column {
                                Text("নিরাপদ ডেমো অভিজ্ঞতা", fontWeight = FontWeight.Bold, color = DeepOrange)
                                Text("এখানে সব লেনদেন শুধু অনুশীলনের জন্য।", fontSize = 12.sp, color = Ink)
                            }
                        }
                    }
                }
                item { SectionTitle("সাম্প্রতিক ডেমো লেনদেন") }
                item { TransactionRow(Icons.Default.Send, "সেন্ড মানি", "01712345678", "− ৳ ৫০০.০০", Color(0xFF168C48)) }
                item { TransactionRow(Icons.Default.PhoneAndroid, "মোবাইল রিচার্জ", "01698765432", "− ৳ ১০০.০০", Color(0xFF2774C8)) }
                item { TransactionRow(Icons.Default.Payments, "ক্যাশ ইন", "ডেমো এন্ট্রি", "+ ৳ ৮০০.০০", Color(0xFF168C48)) }
            } else {
                item {
                    Column(Modifier.padding(20.dp)) {
                        Text(selected, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = DeepOrange)
                        Spacer(Modifier.height(8.dp))
                        Text(when(selected) {
                            "লেনদেন" -> "এখানে আপনার নমুনা লেনদেনের তালিকা দেখানো হবে।"
                            "সাপোর্ট" -> "সহায়তার জন্য: demo@amarwallet.local"
                            else -> "অ্যাকাউন্ট: ডেমো ব্যবহারকারী\nমোবাইল: 01XXXXXXXXX"
                        }, color = Ink, lineHeight = 24.sp)
                        Spacer(Modifier.height(16.dp))
                        Text("এটি পরীক্ষামূলক স্ক্রিন; বাস্তব আর্থিক সেবা নয়।", color = Color.Gray, fontSize = 12.sp)
                    }
                }
            }
        }
    }

    if (dialogService != null) {
        AlertDialog(
            onDismissRequest = { dialogService = null },
            title = { Text(dialogService ?: "ডেমো") },
            text = {
                Column {
                    Text("ডেমো মোবাইল নম্বর")
                    OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("01XXXXXXXXX") }, singleLine = true)
                    Spacer(Modifier.height(8.dp))
                    Text("টাকার পরিমাণ")
                    OutlinedTextField(value = amount, onValueChange = { amount = it.filter { ch -> ch.isDigit() }.take(7) }, label = { Text("পরিমাণ (৳)") }, singleLine = true)
                    Spacer(Modifier.height(8.dp))
                    Text(message, color = Orange, fontSize = 12.sp)
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    message = "ডেমো সম্পন্ন হয়েছে — কোনো টাকা পাঠানো হয়নি।"
                }) { Text("ডেমো চালান", color = Orange) }
            },
            dismissButton = {
                TextButton(onClick = { dialogService = null; message = "এটি শুধু ডেমো। কোনো আসল টাকা লেনদেন হয় না।" }) { Text("বন্ধ") }
            }
        )
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(title, modifier = Modifier.padding(start = 18.dp, top = 20.dp, bottom = 8.dp), fontWeight = FontWeight.Bold, fontSize = 17.sp, color = Ink)
}

@Composable
fun TransactionRow(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, subtitle: String, amount: String, amountColor: Color) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(Modifier.padding(13.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(42.dp).background(Pale, RoundedCornerShape(50)), contentAlignment = Alignment.Center) {
                Icon(icon, null, tint = Orange)
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.SemiBold, color = Ink)
                Text(subtitle, fontSize = 11.sp, color = Color.Gray)
            }
            Text(amount, color = amountColor, fontWeight = FontWeight.Bold, fontSize = 13.sp)
        }
    }
}
