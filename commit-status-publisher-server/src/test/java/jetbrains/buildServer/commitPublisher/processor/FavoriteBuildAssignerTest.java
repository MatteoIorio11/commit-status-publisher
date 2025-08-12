package jetbrains.buildServer.commitPublisher.processor;

import jetbrains.buildServer.BaseTestCase;

import jetbrains.buildServer.commitPublisher.Constants;
import jetbrains.buildServer.favoriteBuilds.FavoriteBuildsManager;
import jetbrains.buildServer.serverSide.BuildPromotion;
import jetbrains.buildServer.serverSide.SBuild;
import jetbrains.buildServer.users.SUser;
import jetbrains.buildServer.users.SimplePropertyKey;
import jetbrains.buildServer.vcs.VcsRootUsernamesManager;
import org.mockito.Mockito;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.Collections;

import static org.mockito.Mockito.*;

@Test
public class FavoriteBuildAssignerTest extends BaseTestCase {

  private FavoriteBuildAssigner myFavoriteBuildAssigner;
  private FavoriteBuildsManager myFavoriteBuildsManager;
  private SBuild mySBuild;
  private SUser myUser1;

  @BeforeMethod
  @Override
  public void setUp() throws Exception {
    super.setUp();

    mySBuild = Mockito.mock(SBuild.class);
    myUser1 = Mockito.mock(SUser.class);
    VcsRootUsernamesManager myVcsRootUsernamesManager = Mockito.mock(VcsRootUsernamesManager.class);
    myFavoriteBuildsManager = Mockito.mock(FavoriteBuildsManager.class);

    //SBuild
    final BuildPromotion buildPromotion = Mockito.mock(BuildPromotion.class);
    when(mySBuild.getBuildPromotion()).thenReturn(buildPromotion);

    //FavoriteBuildsManager
    doNothing().when(myFavoriteBuildsManager).tagBuild(buildPromotion, myUser1);

    //VCS Root Username Manager
    when(myVcsRootUsernamesManager.getUsers(any(), anyString())).thenReturn(Collections.singletonList(myUser1));

    //FavoriteBuildAssigner
    myFavoriteBuildAssigner = new FavoriteBuildAssigner(myFavoriteBuildsManager, myVcsRootUsernamesManager);
  }

  public void should_mark_as_favorite_when_users_checkbox_is_true() {
    when(myUser1.getBooleanProperty(new SimplePropertyKey(Constants.USER_AUTOMATICALLY_MARK_IMPORTANT_BUILDS_AS_FAVORITE_INTERNAL_PROPERTY))).thenReturn(true);
    myFavoriteBuildAssigner.markAsFavorite(mySBuild);
    Mockito.verify(myFavoriteBuildsManager, Mockito.only()).tagBuild(mySBuild.getBuildPromotion(), myUser1);
  }

  public void should_not_mark_as_favorite_when_users_checkbox_is_false() {
    myFavoriteBuildAssigner.markAsFavorite(mySBuild);
    Mockito.verify(myFavoriteBuildsManager, Mockito.never()).tagBuild(mySBuild.getBuildPromotion(), myUser1);
  }
}