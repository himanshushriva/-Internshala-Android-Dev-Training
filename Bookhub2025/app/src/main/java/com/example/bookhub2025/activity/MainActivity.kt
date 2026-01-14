package com.example.bookhub2025.activity

import android.os.Bundle
import android.view.MenuItem
import android.widget.FrameLayout
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.coordinatorlayout.widget.CoordinatorLayout
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.navigation.NavigationView
import com.example.bookhub2025.fragment.AboutAppFragment
import com.example.bookhub2025.fragment.DashboardFragment
import com.example.bookhub2025.fragment.FavouritesFragment
import com.example.bookhub2025.fragment.ProfileFragment
import com.example.bookhub2025.R

class MainActivity : AppCompatActivity() {

    lateinit var drawerLayout: DrawerLayout
    lateinit var coordinatorLayout: CoordinatorLayout
    lateinit var toolbar: Toolbar
    lateinit var navigationView: NavigationView
    lateinit var frameLayout: FrameLayout

    var previousMenuItem: MenuItem? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        drawerLayout = findViewById(R.id.drawerLayout)
        coordinatorLayout = findViewById(R.id.coordinatorLayout)
        toolbar = findViewById(R.id.toolbar)
        navigationView = findViewById(R.id.navigationView)
        frameLayout = findViewById(R.id.frameLayout)

        setUpToolbar()

        openDashboard()

        val actionBarDrawerToggle =
            ActionBarDrawerToggle(          //This toggle makes home button appear as hamburger icon and work
                this@MainActivity,
                drawerLayout,
                R.string.open_drawer,
                R.string.close_drawer
            )
        drawerLayout.addDrawerListener(actionBarDrawerToggle)       //This line enables home button to rotate after the syncState() method is called, if syncState() is not called then hamburger icon will not rotate
        actionBarDrawerToggle.syncState()                           //After this line, home button changes to look as hamburger icon

        /*navigationView.setNavigationItemSelectedListener(object : NavigationView.OnNavigationItemSelectedListener {
            override fun onNavigationItemSelected(p0: MenuItem): Boolean {
                TODO("Not yet implemented")
            }
        })*/

        navigationView.setNavigationItemSelectedListener {      //Add clickListener to Navigation menu buttons

            /*if (previousMenuItem != null) {
                previousMenuItem?.isChecked = false
            }
            it.isCheckable = true   //isCheckable highlight the the text with accent color defined in theme and make the text bold as well (we don't need isChecked method if call isCheckable method)
            it.isChecked = true     //isChecked only make the text bold
            previousMenuItem = it*/

            when (it.itemId) {
                R.id.dashboard -> {
                    openDashboard()
                    drawerLayout.closeDrawers()
                }

                R.id.favourite -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.frameLayout, FavouritesFragment())
                        .commit()
                    supportActionBar?.title = "Favourites"
                    drawerLayout.closeDrawers()
                    //drawerLayout.close()
                }

                R.id.profile -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.frameLayout, ProfileFragment())
                        .commit()
                    supportActionBar?.title = "Profile"
                    drawerLayout.closeDrawers()
                }

                R.id.aboutApp -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.frameLayout, AboutAppFragment())
                        .commit()
                    supportActionBar?.title = "About App"
                    drawerLayout.closeDrawers()
                }
            }
            true                                  //we can return something in lambda function without the keyboard "return"
            //return@setNavigationItemSelectedListener true                   //return statement is not allowed in lambda syntax without specifying the method name with @ symbol to which we are returning the value
        }
    }

    fun setUpToolbar() {

        setSupportActionBar(toolbar)
        //supportActionBar = toolbar                        //Why can't we use this
        getSupportActionBar()?.setTitle("Bookhub")  //Why can't we use this
        supportActionBar?.title = "Bookhub"     // toolbar.title = "Title: Bookhub" // It won't work, but why?
        supportActionBar?.setHomeButtonEnabled(true)        //This line don't make any difference in the working of home button
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }

    fun openDashboard() {
        val fragment = DashboardFragment()
        val transaction = supportFragmentManager.beginTransaction()
        transaction.replace(R.id.frameLayout, fragment)
        transaction.commit()
        supportActionBar?.title = "Dashboard"
        navigationView.setCheckedItem(R.id.dashboard)

        /*if (previousMenuItem != null) {
            navigationView.setCheckedItem(previousMenuItem!!)
        }
        //previousMenuItem?.let { navigationView.setCheckedItem(it) }*/
    }


    //This below method allows us to add clickListener on the ActionBar
    override fun onOptionsItemSelected(item: MenuItem): Boolean {       //This is an overridden method from Activity class that's why we don't need to call it in onCreate method. It is being called by the instance/object of Activity class or by Android Framework

        val id = item.itemId
        if (id == android.R.id.home) {      //Here, home(home button on actionBar) refers to hamburger icon
            drawerLayout.openDrawer(GravityCompat.START)
        }

        return super.onOptionsItemSelected(item)        //Why return keyword here with super keyword?
    }


    override fun onBackPressed() {
        val frag = supportFragmentManager.findFragmentById(R.id.frameLayout)    // It will find the fragment placed in frameLayout before calling the default action of back button "super.onBackPressed()"

        when(frag) {
            !is DashboardFragment -> openDashboard()    // If frameLayout does not hold DashboardFragment() the openDashboard() will be called else onBackPressed() will be called with default behaviour which is defined in from where this method is overridden.
            else -> super.onBackPressed()               // And the default behaviour of back button is to go back to the last activity.
        }
    }
}