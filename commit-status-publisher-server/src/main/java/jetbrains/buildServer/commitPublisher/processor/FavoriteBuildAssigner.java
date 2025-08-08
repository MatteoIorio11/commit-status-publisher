package jetbrains.buildServer.commitPublisher.processor;

import jetbrains.buildServer.favoriteBuilds.FavoriteBuildsManager;
import jetbrains.buildServer.serverSide.BuildPromotion;
import jetbrains.buildServer.serverSide.SBuild;
import jetbrains.buildServer.vcs.SelectPrevBuildPolicy;
import org.jetbrains.annotations.NotNull;

public class FavoriteBuildAssigner extends AbstractFavoriteBuildsAssigner{

  public FavoriteBuildAssigner(@NotNull FavoriteBuildsManager favoriteBuildsManager) {
    super(favoriteBuildsManager);
  }

  @Override
  public void markAsFavorite(@NotNull SBuild build) {
    final BuildPromotion buildPromotion = build.getBuildPromotion();
    build.getCommitters(SelectPrevBuildPolicy.SINCE_LAST_BUILD)
      .getUsers()
      .stream()
      .filter(this::shouldMarkAsFavorite)
      .forEach(user -> myFavoriteBuildsManager.tagBuild(buildPromotion, user));
  }
}
