package com.example.jetpackcompossfirstproject

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.jetpackcompossfirstproject.AppComponents.IntentsChapter.Explicit_Intent.ExplicitIntentExample
import com.example.jetpackcompossfirstproject.AppComponents.IntentsChapter.HomeScreenForIntent
import com.example.jetpackcompossfirstproject.AppComponents.IntentsChapter.Implicit_Intent.MyImplicitIntentExample
import com.example.jetpackcompossfirstproject.CameraPermissionchapter.TakePhotoEaxmple
import com.example.jetpackcompossfirstproject.NavigationComponents.NavGraph
import com.example.jetpackcompossfirstproject.ui.theme.JetPackCompossFirstProjectTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
       enableEdgeToEdge()
        val SampleBitmap : Bitmap= BitmapFactory.decodeResource(
            resources,
            R.drawable.myphoto
        )
        setContent {




            JetPackCompossFirstProjectTheme {

//                SimpleTextStyle()
//                ColorFullText()
//                SelectableText()
//                Password()
                // LinkAdd()
                // DemoButton()
               // SignUpScreen()
//                SignIn()
//                SampleProjectScreen()
                //ScaffoldExample()
                //   MyLazyColumnWithCard()
                // MyLazyRowWithCardAndImage ()

               // MyLazyRealApp()

                // MyStateManagment ()
                // UsingRememberSaveable ()
                //MyViewModel(viewModel = CounterViewModel())
               // NavGraph()
                //NavGraphPara ()
               // MyAlertDialog()
                //MyShowToast()
             //   MySnackBarHost()

               // MyConstraintLayout()
               // NavGraphSplash()

                //HomeScreenOnboarding ()

               // StorageUi(this)
               // SharedPreferencesStorageUi(this)
//                SimpleHorizontalPager()
             //   InternalStorageExample(this)
                //ExternalStorageExample(this)
                //CustomLocationFolderOfExternalStoarge(this)
              //  SavePhotoToDocumentsButton(bitmap = SampleBitmap)


                //***********For Room DataBase****************************
//                val db = NotesDataBase.getDatabase(this)
//                //For check repository layer
//                val repository = NoteRepository(db.notesDao())
//
//                // For ViewModel se hum repository pass karna chate hai to uske liye custom factory create kare ge or esme humara sara Data aa chuka hai
//                val factory = object : ViewModelProvider.Factory{
//                    override fun <T : ViewModel> create(modelClass: Class<T>): T {
//                        return NoteViewModel(repository) as T
//                    }
//                }
//
//                // For All Data ko UI me pass karne ke liye Variable create karnge or es viewModel ke pass sare notes aa chuke hai
//                val viewModel : NoteViewModel = viewModel(factory = factory)
//                NotesAppScreen(viewModel =viewModel)

//                MyNavigationDrawer(content = {})

              // ExplicitIntentExample()
               MyImplicitIntentExample()
            //    TakePhotoEaxmple()
            //    HomeScreenForIntent()
            }
        }
    }


}





