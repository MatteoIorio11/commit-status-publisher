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

  protected boolean shouldMarkAsFavorite(@NotNull SUser user) {
    return TeamCityProperties.getBoolean(Constants.SHOULD_AUTOMATICALLY_MARK_IMPORTANT_BUILDS_AS_FAVORITE) &&
      user.getBooleanProperty(new SimplePropertyKey(Constants.USER_AUTOMATICALLY_MARK_IMPORTANT_BUILDS_AS_FAVORITE_INTERNAL_PROPERTY));
  }

  abstract public void markAsFavorite(@NotNull SBuild build) ;
}
