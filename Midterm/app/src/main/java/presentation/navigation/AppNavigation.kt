package presentation.navigation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import domain.usecase.GetMealDetailsUseCase
import domain.usecase.GetMealsByCategoryUseCase
import presentation.category.CategoryScreen
import presentation.category.CategoryViewModel
import presentation.details.DetailsScreen
import presentation.details.DetailsViewModel
import presentation.details.DetailsViewModelFactory
import presentation.meals.MealsScreen
import presentation.meals.MealsViewModel
import presentation.meals.MealsViewModelFactory


sealed class Screen(
    val route: String
) {

    object Categories : Screen("categories")


    object Meals : Screen("meals/{category}") {

        fun createRoute(category: String): String {
            return "meals/$category"
        }
    }


    object Details : Screen("details/{id}") {

        fun createRoute(id: String): String {
            return "details/$id"
        }
    }
}

@Composable
fun AppNavigation(
    categoryViewModel: CategoryViewModel,
    getMealsByCategoryUseCase: GetMealsByCategoryUseCase,
    getMealDetailsUseCase: GetMealDetailsUseCase

) {

    val navController = rememberNavController()


    NavHost(
        navController = navController,
        startDestination = Screen.Categories.route
    ) {


        composable(
            route = Screen.Categories.route
        ) {

            CategoryScreen(
                viewModel = categoryViewModel,

                onCategoryClick = { category ->

                    navController.navigate(
                        Screen.Meals.createRoute(category)
                    )
                }
            )
        }


        composable(
            route = Screen.Meals.route
        ) { backStackEntry ->


            val category =
                backStackEntry.arguments
                    ?.getString("category")
                    ?: ""


            val mealsViewModel: MealsViewModel =
                viewModel(
                    factory = MealsViewModelFactory(
                        getMealsByCategoryUseCase,
                        category
                    )
                )

            MealsScreen(
                viewModel = mealsViewModel,

                onMealClick = { id ->

                    navController.navigate(
                        Screen.Details.createRoute(id)
                    )
                },

                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = Screen.Details.route
        ){ backStackEntry ->


            val id =
                backStackEntry.arguments
                    ?.getString("id")
                    ?: ""


            val detailsViewModel: DetailsViewModel =
                viewModel(
                    factory =
                        DetailsViewModelFactory(
                            getMealDetailsUseCase,
                            id
                        )
                )


            DetailsScreen(
                viewModel = detailsViewModel,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}