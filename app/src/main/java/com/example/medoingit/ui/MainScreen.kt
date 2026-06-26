package com.example.medoingit.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.medoingit.R
import com.example.medoingit.model.DoctorModel
import com.example.medoingit.viewmodel.MainViewmodel


@Composable
fun MainScreen(viewmodel: MainViewmodel, onDoctorClick: (DoctorModel) -> Unit) {
    val doctorsState by viewmodel.loadDoctors().observeAsState(emptyList())

    MainScreen(doctors = doctorsState, onDoctorClick = onDoctorClick)
}





@Composable
fun MainScreen(
    doctors: List<DoctorModel>?,
    onDoctorClick: (DoctorModel) -> Unit = {}
) {
    var searchText by remember { mutableStateOf("") }
    var selectedBottomIcon by remember { mutableIntStateOf(0) }



    Scaffold(
        bottomBar = {
            BottomAppBar(
                modifier = Modifier.shadow(elevation = 5.dp),
                containerColor = colorResource(R.color.lightGrey),
                tonalElevation = 5.dp
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    BottomItemMenu(
                        iconId = R.drawable.bottom_btn1,
                        title = "Home",
                        isSelected = selectedBottomIcon == 0,
                        onClick = { selectedBottomIcon = 0 }
                    )
                    BottomItemMenu(
                        iconId = R.drawable.bottom_btn2,
                        title = "Explorer",
                        isSelected = selectedBottomIcon == 1,
                        onClick = { selectedBottomIcon = 1 }
                    )
                    BottomItemMenu(
                        iconId = R.drawable.bottom_btn3,
                        title = "Bookmark",
                        isSelected = selectedBottomIcon == 2,
                        onClick = { selectedBottomIcon = 2 }
                    )
                    BottomItemMenu(
                        iconId = R.drawable.bottom_btn4,
                        title = "Profile",
                        isSelected = selectedBottomIcon == 3,
                        onClick = { selectedBottomIcon = 3 }
                    )
                }
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(36.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Hi, Ahmed Sameh",
                            color = Color.Black,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                        Text(
                            text = "What do you feel ?",
                            color = Color.Black,
                            fontSize = 27.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Image(
                        painter = painterResource(R.drawable.bell_icon),
                        contentDescription = null,
                        modifier = Modifier
                            .clickable {}
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = searchText,
                    onValueChange = { searchText = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(55.dp),
                    placeholder = {
                        Text(
                            text = "Health issue or Doctor",
                            color = Color.Gray,
                            fontStyle = FontStyle.Italic
                        )
                    },
                    trailingIcon = {
                        Image(
                            painter = painterResource(R.drawable.search_icon),
                            contentDescription = null
                        )
                    },
                    shape = RoundedCornerShape(12.dp),
                    colors = TextFieldDefaults.colors(
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        focusedContainerColor = colorResource(R.color.lightGrey),
                        unfocusedContainerColor = colorResource(R.color.lightGrey)
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                Image(
                    painter = painterResource(R.drawable.banner),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight()
                )
                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Nearby Doctor",
                        color = Color.Black,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f)
                    )

                    Text(
                        text = "See all",
                        color = colorResource(R.color.green),
                        modifier = Modifier
                            .clickable{ onDoctorClick }
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
            if (doctors==null){
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = colorResource(R.color.green))
                    }
                }

            }else{
                items(doctors) { doctor ->
                    DoctorItem(doctor = doctor, onClick = { onDoctorClick(doctor)})
                    Spacer(modifier = Modifier.height(16.dp))
                }

            }

        }
    }
}

@Composable
fun BottomItemMenu(
    iconId: Int,
    title: String,
    onClick: () -> Unit,
    isSelected: Boolean
) {
    val backgroundColor = if (isSelected) colorResource(R.color.lightGreen) else Color.Transparent
    val contentColor = if (isSelected) colorResource(R.color.green) else Color.LightGray

    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(20))
            .background(backgroundColor)
            .padding(horizontal = 12.dp, vertical = 8.dp)
            .clickable { onClick() },
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Icon(
            painter = painterResource(id = iconId),
            contentDescription = null,
            tint = contentColor
        )
        AnimatedVisibility(visible = isSelected) {
            Row {
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = title,
                    color = contentColor,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
fun DoctorItem(doctor: DoctorModel, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = doctor.Picture,
                contentDescription = null,
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(50.dp))
                    .background(color = colorResource(R.color.grey)),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = doctor.Name,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = doctor.Special,
                    fontSize = 14.sp,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
            Text(
                text = doctor.Cost,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = colorResource(R.color.green),
                modifier = Modifier
                    .background(
                        color = colorResource(R.color.lightGreen),
                        shape = RoundedCornerShape(50.dp)
                    )
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            )
        }
    }
}
