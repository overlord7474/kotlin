package presentation.navigation

import androidx.compose.material3.Text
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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import kotlinx.serialization.Serializable


sealed interface Screen : NavKey {

    @kotlinx.serialization.Serializable
    data object Categories : Screen

    @Serializable
    data class Meals(
        val category: String
    ) : Screen

    @Serializable
    data class Details(
        val id: String
    ) : Screen
}


@Composable
fun AppNavigation(
    categoryViewModel: CategoryViewModel,
    getMealsByCategoryUseCase: GetMealsByCategoryUseCase,
    getMealDetailsUseCase: GetMealDetailsUseCase
) {

    val backStack = rememberNavBackStack(
        Screen.Categories
    )

    NavDisplay(
        backStack = backStack,
        onBack = {
            backStack.removeLastOrNull()
        },
        entryProvider = { key ->

            when (key) {

                Screen.Categories -> {
                    NavEntry(key) {

                        CategoryScreen(
                            viewModel = categoryViewModel,

                            onCategoryClick = { category ->
                                backStack.add(
                                    Screen.Meals(category)
                                )
                            }
                        )
                    }
                }


                is Screen.Meals -> {

                    NavEntry(key) {

                        val mealsViewModel: MealsViewModel =
                            viewModel(
                                factory = MealsViewModelFactory(
                                    getMealsByCategoryUseCase,
                                    key.category
                                )
                            )


                        MealsScreen(
                            viewModel = mealsViewModel,

                            onMealClick = { id ->
                                backStack.add(
                                    Screen.Details(id)
                                )
                            },

                            onBackClick = {
                                backStack.removeLastOrNull()
                            }
                        )
                    }
                }


                is Screen.Details -> {

                    NavEntry(key) {

                        val detailsViewModel: DetailsViewModel =
                            viewModel(
                                factory = DetailsViewModelFactory(
                                    getMealDetailsUseCase,
                                    key.id
                                )
                            )


                        DetailsScreen(
                            viewModel = detailsViewModel,

                            onBackClick = {
                                backStack.removeLastOrNull()
                            }
                        )
                    }
                }


                else -> error("Unknown destination ---- $key")
            }
        }
    )
}