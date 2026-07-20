package com.example.midterm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.midterm.ui.theme.MidtermTheme
import data.remote.RetrofitInstance
import data.repository2.MealRepositoryImpl
import domain.usecase.GetCategoriesUseCase
import presentation.category.CategoryScreen
import presentation.category.CategoryViewModel
import androidx.activity.viewModels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.compose.runtime.collectAsState
import domain.usecase.GetMealDetailsUseCase
import domain.usecase.GetMealsByCategoryUseCase
import presentation.navigation.AppNavigation
import designsystem.theme.RecipeTheme

class MainActivity : ComponentActivity() {

    private val categoryViewModel: CategoryViewModel by viewModels {

        object : ViewModelProvider.Factory {

            override fun <T : ViewModel> create(
                modelClass: Class<T>
            ): T {

                val api = RetrofitInstance.mealApi

                val repository =
                    MealRepositoryImpl(api)

                val useCase =
                    GetCategoriesUseCase(repository)


                return CategoryViewModel(useCase) as T
            }
        }
    }


    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        val api = RetrofitInstance.mealApi
        val repository = MealRepositoryImpl(api)

        val getMealsByCategoryUseCase =
            GetMealsByCategoryUseCase(repository)
        val getMealDetailsUseCase =
            GetMealDetailsUseCase(repository)

        setContent {

            RecipeTheme {
                AppNavigation(
                    categoryViewModel = categoryViewModel,
                    getMealsByCategoryUseCase = getMealsByCategoryUseCase,
                    getMealDetailsUseCase = getMealDetailsUseCase
                )
            }
        }
    }
}
