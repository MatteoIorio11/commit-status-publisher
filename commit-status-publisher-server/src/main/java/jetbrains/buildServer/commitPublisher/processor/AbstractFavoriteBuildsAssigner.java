package jetbrains.buildServer.commitPublisher.processor;


import jetbrains.buildServer.commitPublisher.Constants;
import jetbrains.buildServer.favoriteBuilds.FavoriteBuildsManager;
import jetbrains.buildServer.serverSide.SBuild;
import jetbrains.buildServer.serverSide.TeamCityProperties;
import jetbrains.buildServer.users.SUser;
import jetbrains.buildServer.users.SimplePropertyKey;
import org.jetbrains.annotations.NotNull;

public abstract class AbstractFavoriteBuildsAssigner {

  protected final FavoriteBuildsManager myFavoriteBuildsManager;

  protected AbstractFavoriteBuildsAssigner(@NotNull  FavoriteBuildsManager favoriteBuildsManager) {
    myFavoriteBuildsManager = favoriteBuildsManager;
  }

  /**
   * Check if it is possible to mark as favorite an important build.
   * @param user {@link SUser} object used for querying specific internal properties.
   * @return a boolean representing if it is possible to mark continue the procedure of marking.
   */
  protected boolean shouldMarkAsFavorite(@NotNull SUser user) {
    return TeamCityProperties.getBoolean(Constants.SHOULD_AUTOMATICALLY_MARK_IMPORTANT_BUILDS_AS_FAVORITE) &&
      user.getBooleanProperty(new SimplePropertyKey(Constants.USER_AUTOMATICALLY_MARK_IMPORTANT_BUILDS_AS_FAVORITE_INTERNAL_PROPERTY));
  }

  /**
   * Mark the input build as favorite for each of committer.
   * @param build {@link  SBuild} object that represents the current build.
   */
  abstract public void markAsFavorite(@NotNull SBuild build) ;
}
