package com.example.lab4.ui.home

import android.os.Bundle
import android.view.MenuItem
import androidx.activity.viewModels
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.navigation.NavigationView
import com.example.lab4.R
import com.example.lab4.ui.MainViewModel

class MainActivity : AppCompatActivity(), NavigationView.OnNavigationItemSelectedListener {

    private lateinit var drawerLayout: DrawerLayout
    private lateinit var navController: NavController
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        drawerLayout = findViewById(R.id.drawerLayout)
        val navView = findViewById<NavigationView>(R.id.navView)
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)

        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.navHostFragment) as NavHostFragment
        navController = navHostFragment.navController

        val toggle = ActionBarDrawerToggle(
            this, drawerLayout, toolbar,
            R.string.nav_open, R.string.nav_close
        )

        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        toggle.drawerArrowDrawable.color = getColor(R.color.text_primary)

        navView.setNavigationItemSelectedListener(this)
        bottomNav.setupWithNavController(navController)

        navController.addOnDestinationChangedListener { _, destination, _ ->
            val title = if (destination.id == R.id.categoryFragment) {
                viewModel.getSelectedCategory()?.let {
                    getString(it.nameRes)
                } ?: destination.label
            } else {
                destination.label
            }

            supportActionBar?.title = title
        }
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START)
                } else {
                    isEnabled = false
                    onBackPressedDispatcher.onBackPressed()
                }
            }
        })
    }

    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        val categoryMap = mapOf(
            R.id.nav_restaurants to 1,
            R.id.nav_parks to 2,
            R.id.nav_hotels to 3,
            R.id.nav_museums to 4,
            R.id.nav_entertainment to 5
        )

        when (item.itemId) {
            in categoryMap.keys -> {
                viewModel.selectCategory(categoryMap[item.itemId]!!)
                if (navController.currentDestination?.id != R.id.categoryFragment) {
                    navController.navigate(R.id.categoryFragment)
                }
            }

            R.id.nav_about -> navController.navigate(R.id.aboutFragment)
            R.id.nav_settings -> navController.navigate(R.id.settingsFragment)
        }

        drawerLayout.closeDrawer(GravityCompat.START)
        return true
    }
}
