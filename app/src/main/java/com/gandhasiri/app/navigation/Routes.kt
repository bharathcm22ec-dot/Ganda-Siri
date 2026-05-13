package com.gandhasiri.app.navigation

/**
 * Route constants for the Gandha-Siri navigation graph.
 */
object Routes {
    const val LOGIN = "login"
    const val DASHBOARD = "dashboard"
    const val TREES = "trees"
    const val SECURITY = "security"
    const val TREE_DETAIL = "tree_detail/{treeId}"
    const val ADD_TREE = "add_tree"

    fun treeDetail(treeId: Long) = "tree_detail/$treeId"
}
