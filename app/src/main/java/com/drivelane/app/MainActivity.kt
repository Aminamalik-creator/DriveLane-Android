package com.drivelane.app

import android.os.Bundle
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.tween
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import coil.compose.AsyncImage

private val Ink = Color(0xFF21164A)          // Deep violet typography
private val Lime = Color(0xFF6738E8)         // Premium purple accent
private val Muted = Color(0xFF77718F)        // Secondary text
private val SurfaceDark = Color(0xFFFFFFFF) // crisp card surface
private val AppBackground = Color(0xFFF5F1FF) // soft lavender background
private val SoftAccent = Color(0xFFEAE1FF)
private val NavyPanel = Color(0xFF4930A8)
private val Teal = Color(0xFFB84DEB)

data class Car(val name:String,val trim:String,val price:String,val year:String,val km:String,val city:String,val image:String,val tag:String)
private val cars = listOf(
    Car("Toyota Corolla", "Altis Grande 1.8", "PKR 7.85 lac", "2022", "32,000 km", "Islamabad", "https://images.unsplash.com/photo-1621007947382-bb3c3994e3fb?w=1000", "FEATURED"),
    Car("Honda Civic", "Oriel 1.5 Turbo", "PKR 1.12 crore", "2023", "18,500 km", "Lahore", "https://images.unsplash.com/photo-1594070319944-7c0cbebb6f58?w=1000", "LOW MILEAGE"),
    Car("Kia Sportage", "AWD 2.0", "PKR 89.5 lac", "2021", "41,000 km", "Rawalpindi", "https://images.unsplash.com/photo-1519641471654-76ce0107ad1b?w=1000", "GOOD DEAL"),
    Car("Suzuki Swift", "GLX CVT", "PKR 43.5 lac", "2024", "9,000 km", "Karachi", "https://images.unsplash.com/photo-1549317661-bd32c8ce0db2?w=1000", "NEW ARRIVAL")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); setContent { DriveLaneApp() } }
}

@Composable fun DriveLaneApp() {
    var tab by remember { mutableStateOf("Explore") }
    var selected by remember { mutableStateOf<Car?>(null) }
    var search by remember { mutableStateOf("") }
    var filter by remember { mutableStateOf("All") }
    var saved by remember { mutableStateOf(setOf<String>()) }
    var showSell by remember { mutableStateOf(false) }
    MaterialTheme(colorScheme = lightColorScheme(primary=Lime, secondary=Teal, background=AppBackground, surface=SurfaceDark, onPrimary=Color.White, onBackground=Ink, onSurface=Ink)) {
        Surface(Modifier.fillMaxSize(), color=AppBackground) {
            if (selected != null) CarDetail(selected!!, saved.contains(selected!!.name), { saved = if(saved.contains(selected!!.name)) saved-selected!!.name else saved+selected!!.name }, { selected=null })
            else if (showSell) SellScreen { showSell=false }
            else Column(Modifier.fillMaxSize()) {
                when(tab) {
                    "Explore" -> ExploreScreen(search,{search=it},filter,{filter=it},cars.filter { it.name.contains(search,true) || it.city.contains(search,true) },saved,{ selected=it })
                    "Saved" -> SavedScreen(cars.filter { saved.contains(it.name) },{selected=it})
                    "Sell" -> SellScreen { tab="Explore" }
                    "Garage" -> SimpleScreen("My Garage", "Your vehicles and active listings will appear here.", Icons.Default.DirectionsCar)
                    else -> ProfileScreen()
                }
                NavigationBar(containerColor=Color.White, contentColor=Ink) {
                    listOf(Triple("Explore",Icons.Default.Explore,"Explore"),Triple("Saved",Icons.Default.FavoriteBorder,"Saved"),Triple("Sell",Icons.Default.AddCircle,"Sell"),Triple("Garage",Icons.Default.DirectionsCar,"Garage"),Triple("Profile",Icons.Default.Person,"Profile")).forEach { (label,icon,route) ->
                        NavigationBarItem(selected=tab==route,onClick={ if(route=="Sell") showSell=true else tab=route },icon={Icon(icon,null)},label={Text(label,fontSize=10.sp)},colors=NavigationBarItemDefaults.colors(selectedIconColor=Lime,selectedTextColor=Lime,indicatorColor=SoftAccent,unselectedIconColor=Muted,unselectedTextColor=Muted))
                    }
                }
            }
        }
    }
}

@Composable fun ExploreScreen(search:String,onSearch:(String)->Unit,filter:String,onFilter:(String)->Unit,list:List<Car>,saved:Set<String>,open:(Car)->Unit) {
    LazyColumn(contentPadding=PaddingValues(start=20.dp,end=20.dp,top=22.dp,bottom=18.dp), verticalArrangement=Arrangement.spacedBy(16.dp)) {
        item { AnimatedVisibility(visible=true, enter=fadeIn(tween(500))+slideInVertically(initialOffsetY={it/5}, animationSpec=tween(500))) { Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(20.dp)).background(NavyPanel).padding(18.dp), verticalAlignment=Alignment.CenterVertically) { Column(Modifier.weight(1f)) { Text("DRIVELANE SELECT",color=Color(0xFFFFC18F),fontSize=10.sp,fontWeight=FontWeight.Bold,letterSpacing=2.sp); Text("A better way to\nfind your next car.",color=Color.White,fontSize=21.sp,fontWeight=FontWeight.Bold,lineHeight=26.sp); Text("Explore trusted-style listings",color=Color(0xFFD5DFEA),fontSize=11.sp,modifier=Modifier.padding(top=6.dp)) }; Icon(Icons.Default.DirectionsCar,null,tint=Color(0xFFFFB27B),modifier=Modifier.size(52.dp)) } } }
        item { Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween,verticalAlignment=Alignment.CenterVertically) { Column { Text("GOOD TO SEE YOU",color=Muted,fontWeight=FontWeight.Bold,letterSpacing=1.5.sp,fontSize=10.sp); Text("Find your next drive.",color=Ink,fontSize=25.sp,fontWeight=FontWeight.Bold) }; Box(Modifier.size(42.dp).clip(CircleShape).background(SurfaceDark),contentAlignment=Alignment.Center){Icon(Icons.Default.NotificationsNone,null,tint=Ink)} } }
        item { Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(18.dp)).background(Color.White).padding(horizontal=14.dp,vertical=5.dp),verticalAlignment=Alignment.CenterVertically) { Icon(Icons.Default.Search,null,tint=Muted); Spacer(Modifier.width(8.dp)); TextField(search,onSearch,placeholder={Text("Search make, model or city",color=Muted,fontSize=13.sp)},singleLine=true,colors=TextFieldDefaults.colors(focusedContainerColor=Color.White,unfocusedContainerColor=Color.White,focusedIndicatorColor=Color.Transparent,unfocusedIndicatorColor=Color.Transparent),modifier=Modifier.weight(1f)) } }
        item { Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.spacedBy(9.dp)) { listOf("All","Sedan","SUV","Hatchback").forEach { c -> FilterChip(selected=filter==c,onClick={onFilter(c)},label={Text(c)},colors=FilterChipDefaults.filterChipColors(selectedContainerColor=Lime,selectedLabelColor=Ink,containerColor=SurfaceDark,labelColor=Ink)) } } }
        item { Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween,verticalAlignment=Alignment.CenterVertically){ Text("Handpicked for you",fontSize=20.sp,fontWeight=FontWeight.Bold); Text("${list.size} cars",color=Muted,fontSize=12.sp) } }
        items(list) { car -> CarCard(car,saved.contains(car.name)){open(car)} }
        item { Text("DriveLane • Your next journey starts here",color=Muted,fontSize=11.sp,modifier=Modifier.padding(vertical=8.dp)) }
    }
}

@Composable fun CarCard(car:Car,isSaved:Boolean,open:()->Unit) {
    Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(22.dp)).background(SurfaceDark).animateContentSize().clickable{open()}) {
        Box { AsyncImage(car.image,null,Modifier.fillMaxWidth().height(185.dp),contentScale=ContentScale.Crop); Text(car.tag,Modifier.padding(12.dp).clip(RoundedCornerShape(7.dp)).background(Lime).padding(horizontal=9.dp,vertical=5.dp),color=Ink,fontSize=9.sp,fontWeight=FontWeight.Black); Box(Modifier.align(Alignment.TopEnd).padding(10.dp).size(38.dp).clip(CircleShape).background(Color.White.copy(alpha=.94f)),contentAlignment=Alignment.Center) { Icon(if(isSaved) Icons.Default.Favorite else Icons.Default.FavoriteBorder,null,tint=if(isSaved)Lime else Ink) } }
        Column(Modifier.padding(15.dp)) { Text(car.name,color=Ink,fontSize=19.sp,fontWeight=FontWeight.Bold); Text(car.trim,color=Muted,fontSize=12.sp); Spacer(Modifier.height(10.dp)); Text(car.price,color=Ink,fontWeight=FontWeight.ExtraBold,fontSize=18.sp); Spacer(Modifier.height(10.dp)); Row(horizontalArrangement=Arrangement.spacedBy(13.dp)){ Meta(Icons.Default.CalendarMonth,car.year); Meta(Icons.Default.Speed,car.km); Meta(Icons.Default.LocationOn,car.city) } }
    }
}
@Composable fun Meta(icon:androidx.compose.ui.graphics.vector.ImageVector,value:String){ Row(verticalAlignment=Alignment.CenterVertically){Icon(icon,null,tint=Muted,modifier=Modifier.size(13.dp)); Spacer(Modifier.width(4.dp)); Text(value,color=Muted,fontSize=10.sp)} }

@Composable fun CarDetail(car:Car,isSaved:Boolean,toggle:()->Unit,back:()->Unit){ Column(Modifier.fillMaxSize()) { Row(Modifier.fillMaxWidth().padding(18.dp),verticalAlignment=Alignment.CenterVertically){IconButton(back){Icon(Icons.Default.ArrowBack,null,tint=Ink)};Text("Vehicle details",color=Ink,fontWeight=FontWeight.Bold,fontSize=19.sp)}; LazyColumn { item { AsyncImage(car.image,null,Modifier.fillMaxWidth().height(260.dp),contentScale=ContentScale.Crop) }; item { Column(Modifier.padding(20.dp)){Text(car.name,color=Ink,fontSize=27.sp,fontWeight=FontWeight.Bold);Text(car.trim,color=Muted);Text(car.price,color=Lime,fontSize=24.sp,fontWeight=FontWeight.Bold,modifier=Modifier.padding(vertical=14.dp));Row(horizontalArrangement=Arrangement.spacedBy(18.dp)){Meta(Icons.Default.CalendarMonth,car.year);Meta(Icons.Default.Speed,car.km);Meta(Icons.Default.LocationOn,car.city)};Spacer(Modifier.height(22.dp));Text("Vehicle overview",fontWeight=FontWeight.Bold,fontSize=19.sp);Text("Explore this ${car.name} listing. Contact the seller to confirm availability, condition and documents.",color=Muted,modifier=Modifier.padding(vertical=10.dp));Button(onClick=toggle,colors=ButtonDefaults.buttonColors(containerColor=Lime,contentColor=Ink),modifier=Modifier.fillMaxWidth()){Icon(if(isSaved)Icons.Default.Favorite else Icons.Default.FavoriteBorder,null);Text(if(isSaved)" Saved to favourites" else " Save this car")};OutlinedButton(onClick={},modifier=Modifier.fillMaxWidth()){Icon(Icons.Default.ChatBubbleOutline,null);Text(" Contact seller")}} } } } }

@Composable fun SavedScreen(list:List<Car>,open:(Car)->Unit){Column(Modifier.fillMaxSize().padding(20.dp)){Text("Saved cars",color=Ink,fontSize=26.sp,fontWeight=FontWeight.Bold);Text("Your shortlist, all in one place",color=Muted);Spacer(Modifier.height(18.dp));if(list.isEmpty())Text("No saved cars yet. Tap the heart on a car to save it.",color=Muted) else LazyColumn(verticalArrangement=Arrangement.spacedBy(14.dp)){items(list){CarCard(it,true){open(it)}}}}}
@Composable fun SellScreen(done:()->Unit){var make by remember{mutableStateOf("")};var model by remember{mutableStateOf("")};var price by remember{mutableStateOf("")};Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(22.dp)){Text("Sell your car",color=Ink,fontSize=27.sp,fontWeight=FontWeight.Bold);Text("Create a listing in a few simple steps.",color=Muted);Spacer(Modifier.height(24.dp));Text("Vehicle information",color=Ink,fontWeight=FontWeight.Bold);Spacer(Modifier.height(12.dp));OutlinedTextField(make,{make=it},label={Text("Make (e.g. Toyota)")},modifier=Modifier.fillMaxWidth());OutlinedTextField(model,{model=it},label={Text("Model and variant")},modifier=Modifier.fillMaxWidth());OutlinedTextField(price,{price=it},label={Text("Asking price (PKR)")},modifier=Modifier.fillMaxWidth());Spacer(Modifier.height(18.dp));Button(onClick=done,enabled=make.isNotBlank()&&model.isNotBlank()&&price.isNotBlank(),modifier=Modifier.fillMaxWidth(),colors=ButtonDefaults.buttonColors(containerColor=Lime,contentColor=Ink)){Text("Preview listing")};Text("Demo form: publishing and seller accounts require a connected backend.",color=Muted,fontSize=11.sp,modifier=Modifier.padding(top=12.dp))}}
@Composable fun SimpleScreen(title:String,body:String,icon:androidx.compose.ui.graphics.vector.ImageVector){Column(Modifier.fillMaxSize().padding(24.dp),verticalArrangement=Arrangement.Center,horizontalAlignment=Alignment.CenterHorizontally){Icon(icon,null,tint=Lime,modifier=Modifier.size(52.dp));Text(title,color=Ink,fontSize=26.sp,fontWeight=FontWeight.Bold);Text(body,color=Muted)} }
@Composable fun ProfileScreen(){Column(Modifier.fillMaxSize().padding(22.dp)){Text("Your account",color=Ink,fontSize=27.sp,fontWeight=FontWeight.Bold);Text("Manage your DriveLane experience",color=Muted);Spacer(Modifier.height(25.dp));listOf("Sign in / Create account","Personal information","My listings","Settings","Help & support").forEach { Row(Modifier.fillMaxWidth().clickable{}.padding(vertical=17.dp),horizontalArrangement=Arrangement.SpaceBetween){Text(it,color=Ink);Icon(Icons.Default.ChevronRight,null,tint=Muted)};HorizontalDivider(color=SurfaceDark) }}}
