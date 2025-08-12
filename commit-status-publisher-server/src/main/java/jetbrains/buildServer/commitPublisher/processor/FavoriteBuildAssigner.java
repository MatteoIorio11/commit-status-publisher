package jetbrains.buildServer.commitPublisher.processor;

import jetbrains.buildServer.commitPublisher.Constants;
import jetbrains.buildServer.favoriteBuilds.FavoriteBuildsManager;
import jetbrains.buildServer.serverSide.BuildPromotion;
import jetbrains.buildServer.serverSide.SBuild;
import jetbrains.buildServer.vcs.VcsRootInstanceEntry;
import jetbrains.buildServer.vcs.VcsRootUsernamesManager;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

public class FavoriteBuildAssigner extends AbstractFavoriteBuildsAssigner{

  private final VcsRootUsernamesManager myVcsRootUsernamesManager;

  public FavoriteBuildAssigner(@NotNull FavoriteBuildsManager favoriteBuildsManager,
                               @NotNull VcsRootUsernamesManager vcsRootUsernamesManager) {
    super(favoriteBuildsManager);
    myVcsRootUsernamesManager = vcsRootUsernamesManager;
  }

  @Override
  public void markAsFavorite(@NotNull SBuild build) {
    final BuildPromotion buildPromotion = build.getBuildPromotion();
    Optional.ofNullable(build.getParametersProvider().get(Constants.BUILD_PULL_REQUEST_AUTHOR_PARAMETER))
            .ifPresent(pullRequestAuthor -> {
              build.getVcsRootEntries().stream()
                      .map(VcsRootInstanceEntry::getVcsRoot)
                      .forEach(vcsRoot -> {
                        myVcsRootUsernamesManager.getUsers(vcsRoot, pullRequestAuthor).stream()
                                .filter(this::shouldMarkAsFavorite)
                                .forEach(candidate -> {
                                  myFavoriteBuildsManager.tagBuild(buildPromotion, candidate);
                                });
                      });
            });
  }
}
