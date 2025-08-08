package jetbrains.buildServer.commitPublisher.processor;


import jetbrains.buildServer.favoriteBuilds.FavoriteBuildsManager;
import jetbrains.buildServer.serverSide.SBuild;
import jetbrains.buildServer.users.SUser;
import org.jetbrains.annotations.NotNull;

public abstract class AbstractFavoriteBuildsAssigner {
  
  private final FavoriteBuildsManager myFavoriteBuildsManager;

  protected AbstractFavoriteBuildsAssigner(@NotNull  FavoriteBuildsManager favoriteBuildsManager) {
    myFavoriteBuildsManager = favoriteBuildsManager;
  }

  private boolean shouldMarkAsFavorite(@NotNull SUser user) {
    return false;
  }

  abstract void markAsFavorite(@NotNull SBuild build) ;
}
