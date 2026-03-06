package com.smarttoilet.app;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.smarttoilet.app.data.remote.firebase.SmartToiletMessagingService;
import com.smarttoilet.app.data.remote.firebase.SmartToiletMessagingService_MembersInjector;
import com.smarttoilet.app.data.remote.firebase.firestore.AlertFirestoreSource;
import com.smarttoilet.app.data.remote.firebase.firestore.CleaningLogFirestoreSource;
import com.smarttoilet.app.data.remote.firebase.firestore.ToiletFirestoreSource;
import com.smarttoilet.app.data.repository.AlertRepositoryImpl;
import com.smarttoilet.app.data.repository.AuthRepositoryImpl;
import com.smarttoilet.app.data.repository.CleaningLogRepositoryImpl;
import com.smarttoilet.app.data.repository.ReportRepositoryImpl;
import com.smarttoilet.app.data.repository.ToiletRepositoryImpl;
import com.smarttoilet.app.data.simulator.DatabaseSeeder;
import com.smarttoilet.app.data.simulator.SensorSimulator;
import com.smarttoilet.app.di.AppModule_ProvideFirebaseAuthFactory;
import com.smarttoilet.app.di.AppModule_ProvideFirebaseFirestoreFactory;
import com.smarttoilet.app.domain.usecase.alert.CreateAlertUseCase;
import com.smarttoilet.app.domain.usecase.auth.GetCurrentUserUseCase;
import com.smarttoilet.app.domain.usecase.auth.LoginUseCase;
import com.smarttoilet.app.domain.usecase.cleaning.MarkAsCleanedUseCase;
import com.smarttoilet.app.domain.usecase.hygiene.CalculateHygieneScoreUseCase;
import com.smarttoilet.app.domain.usecase.report.ExportCsvUseCase;
import com.smarttoilet.app.domain.usecase.report.ExportPdfUseCase;
import com.smarttoilet.app.domain.usecase.report.GenerateReportUseCase;
import com.smarttoilet.app.domain.usecase.toilet.GetAllToiletsUseCase;
import com.smarttoilet.app.domain.usecase.toilet.GetAssignedToiletsUseCase;
import com.smarttoilet.app.presentation.MainActivity;
import com.smarttoilet.app.presentation.MainViewModel;
import com.smarttoilet.app.presentation.MainViewModel_HiltModules_KeyModule_ProvideFactory;
import com.smarttoilet.app.presentation.admin.AdminDashboardViewModel;
import com.smarttoilet.app.presentation.admin.AdminDashboardViewModel_HiltModules_KeyModule_ProvideFactory;
import com.smarttoilet.app.presentation.auth.LoginViewModel;
import com.smarttoilet.app.presentation.auth.LoginViewModel_HiltModules_KeyModule_ProvideFactory;
import com.smarttoilet.app.presentation.staff.StaffDashboardViewModel;
import com.smarttoilet.app.presentation.staff.StaffDashboardViewModel_HiltModules_KeyModule_ProvideFactory;
import com.smarttoilet.app.presentation.staff.StaffToiletDetailViewModel;
import com.smarttoilet.app.presentation.staff.StaffToiletDetailViewModel_HiltModules_KeyModule_ProvideFactory;
import com.smarttoilet.app.presentation.supervisor.SupervisorDashboardViewModel;
import com.smarttoilet.app.presentation.supervisor.SupervisorDashboardViewModel_HiltModules_KeyModule_ProvideFactory;
import com.smarttoilet.app.presentation.supervisor.SupervisorToiletDetailViewModel;
import com.smarttoilet.app.presentation.supervisor.SupervisorToiletDetailViewModel_HiltModules_KeyModule_ProvideFactory;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava"
})
public final class DaggerSmartToiletApp_HiltComponents_SingletonC {
  private DaggerSmartToiletApp_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private ApplicationContextModule applicationContextModule;

    private Builder() {
    }

    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      this.applicationContextModule = Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    public SmartToiletApp_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements SmartToiletApp_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private SavedStateHandleHolder savedStateHandleHolder;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ActivityRetainedCBuilder savedStateHandleHolder(
        SavedStateHandleHolder savedStateHandleHolder) {
      this.savedStateHandleHolder = Preconditions.checkNotNull(savedStateHandleHolder);
      return this;
    }

    @Override
    public SmartToiletApp_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements SmartToiletApp_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public SmartToiletApp_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements SmartToiletApp_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public SmartToiletApp_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements SmartToiletApp_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public SmartToiletApp_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements SmartToiletApp_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public SmartToiletApp_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements SmartToiletApp_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public SmartToiletApp_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements SmartToiletApp_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public SmartToiletApp_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends SmartToiletApp_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    private ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends SmartToiletApp_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    private FragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }
  }

  private static final class ViewCImpl extends SmartToiletApp_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    private ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends SmartToiletApp_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectMainActivity(MainActivity arg0) {
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Set<String> getViewModelKeys() {
      return ImmutableSet.<String>of(AdminDashboardViewModel_HiltModules_KeyModule_ProvideFactory.provide(), LoginViewModel_HiltModules_KeyModule_ProvideFactory.provide(), MainViewModel_HiltModules_KeyModule_ProvideFactory.provide(), StaffDashboardViewModel_HiltModules_KeyModule_ProvideFactory.provide(), StaffToiletDetailViewModel_HiltModules_KeyModule_ProvideFactory.provide(), SupervisorDashboardViewModel_HiltModules_KeyModule_ProvideFactory.provide(), SupervisorToiletDetailViewModel_HiltModules_KeyModule_ProvideFactory.provide());
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }
  }

  private static final class ViewModelCImpl extends SmartToiletApp_HiltComponents.ViewModelC {
    private final SavedStateHandle savedStateHandle;

    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<AdminDashboardViewModel> adminDashboardViewModelProvider;

    private Provider<LoginViewModel> loginViewModelProvider;

    private Provider<MainViewModel> mainViewModelProvider;

    private Provider<StaffDashboardViewModel> staffDashboardViewModelProvider;

    private Provider<StaffToiletDetailViewModel> staffToiletDetailViewModelProvider;

    private Provider<SupervisorDashboardViewModel> supervisorDashboardViewModelProvider;

    private Provider<SupervisorToiletDetailViewModel> supervisorToiletDetailViewModelProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.savedStateHandle = savedStateHandleParam;
      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    private GetAllToiletsUseCase getAllToiletsUseCase() {
      return new GetAllToiletsUseCase(singletonCImpl.toiletRepositoryImplProvider.get());
    }

    private GetCurrentUserUseCase getCurrentUserUseCase() {
      return new GetCurrentUserUseCase(singletonCImpl.authRepositoryImplProvider.get());
    }

    private GenerateReportUseCase generateReportUseCase() {
      return new GenerateReportUseCase(singletonCImpl.reportRepositoryImplProvider.get(), singletonCImpl.cleaningLogRepositoryImplProvider.get(), singletonCImpl.alertRepositoryImplProvider.get());
    }

    private ExportPdfUseCase exportPdfUseCase() {
      return new ExportPdfUseCase(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));
    }

    private ExportCsvUseCase exportCsvUseCase() {
      return new ExportCsvUseCase(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));
    }

    private LoginUseCase loginUseCase() {
      return new LoginUseCase(singletonCImpl.authRepositoryImplProvider.get());
    }

    private GetAssignedToiletsUseCase getAssignedToiletsUseCase() {
      return new GetAssignedToiletsUseCase(singletonCImpl.toiletRepositoryImplProvider.get());
    }

    private MarkAsCleanedUseCase markAsCleanedUseCase() {
      return new MarkAsCleanedUseCase(singletonCImpl.toiletRepositoryImplProvider.get(), singletonCImpl.cleaningLogRepositoryImplProvider.get(), singletonCImpl.alertRepositoryImplProvider.get());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.adminDashboardViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.loginViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.mainViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.staffDashboardViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.staffToiletDetailViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.supervisorDashboardViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
      this.supervisorToiletDetailViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 6);
    }

    @Override
    public Map<String, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return ImmutableMap.<String, javax.inject.Provider<ViewModel>>builderWithExpectedSize(7).put("com.smarttoilet.app.presentation.admin.AdminDashboardViewModel", ((Provider) adminDashboardViewModelProvider)).put("com.smarttoilet.app.presentation.auth.LoginViewModel", ((Provider) loginViewModelProvider)).put("com.smarttoilet.app.presentation.MainViewModel", ((Provider) mainViewModelProvider)).put("com.smarttoilet.app.presentation.staff.StaffDashboardViewModel", ((Provider) staffDashboardViewModelProvider)).put("com.smarttoilet.app.presentation.staff.StaffToiletDetailViewModel", ((Provider) staffToiletDetailViewModelProvider)).put("com.smarttoilet.app.presentation.supervisor.SupervisorDashboardViewModel", ((Provider) supervisorDashboardViewModelProvider)).put("com.smarttoilet.app.presentation.supervisor.SupervisorToiletDetailViewModel", ((Provider) supervisorToiletDetailViewModelProvider)).build();
    }

    @Override
    public Map<String, Object> getHiltViewModelAssistedMap() {
      return ImmutableMap.<String, Object>of();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.smarttoilet.app.presentation.admin.AdminDashboardViewModel 
          return (T) new AdminDashboardViewModel(viewModelCImpl.getAllToiletsUseCase(), viewModelCImpl.getCurrentUserUseCase(), viewModelCImpl.generateReportUseCase(), viewModelCImpl.exportPdfUseCase(), viewModelCImpl.exportCsvUseCase(), singletonCImpl.alertRepositoryImplProvider.get(), singletonCImpl.authRepositoryImplProvider.get(), singletonCImpl.databaseSeederProvider.get(), singletonCImpl.sensorSimulatorProvider.get());

          case 1: // com.smarttoilet.app.presentation.auth.LoginViewModel 
          return (T) new LoginViewModel(viewModelCImpl.loginUseCase());

          case 2: // com.smarttoilet.app.presentation.MainViewModel 
          return (T) new MainViewModel(singletonCImpl.authRepositoryImplProvider.get());

          case 3: // com.smarttoilet.app.presentation.staff.StaffDashboardViewModel 
          return (T) new StaffDashboardViewModel(viewModelCImpl.getAssignedToiletsUseCase(), singletonCImpl.authRepositoryImplProvider.get(), singletonCImpl.alertRepositoryImplProvider.get());

          case 4: // com.smarttoilet.app.presentation.staff.StaffToiletDetailViewModel 
          return (T) new StaffToiletDetailViewModel(viewModelCImpl.savedStateHandle, singletonCImpl.toiletRepositoryImplProvider.get(), singletonCImpl.alertRepositoryImplProvider.get(), singletonCImpl.cleaningLogRepositoryImplProvider.get(), singletonCImpl.authRepositoryImplProvider.get(), viewModelCImpl.markAsCleanedUseCase());

          case 5: // com.smarttoilet.app.presentation.supervisor.SupervisorDashboardViewModel 
          return (T) new SupervisorDashboardViewModel(viewModelCImpl.getAllToiletsUseCase(), viewModelCImpl.getCurrentUserUseCase(), singletonCImpl.alertRepositoryImplProvider.get(), singletonCImpl.authRepositoryImplProvider.get());

          case 6: // com.smarttoilet.app.presentation.supervisor.SupervisorToiletDetailViewModel 
          return (T) new SupervisorToiletDetailViewModel(viewModelCImpl.savedStateHandle, singletonCImpl.toiletRepositoryImplProvider.get(), singletonCImpl.alertRepositoryImplProvider.get(), singletonCImpl.cleaningLogRepositoryImplProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends SmartToiletApp_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    private Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    private ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
        SavedStateHandleHolder savedStateHandleHolderParam) {
      this.singletonCImpl = singletonCImpl;

      initialize(savedStateHandleHolderParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle 
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends SmartToiletApp_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }

    @Override
    public void injectSmartToiletMessagingService(SmartToiletMessagingService arg0) {
      injectSmartToiletMessagingService2(arg0);
    }

    @CanIgnoreReturnValue
    private SmartToiletMessagingService injectSmartToiletMessagingService2(
        SmartToiletMessagingService instance) {
      SmartToiletMessagingService_MembersInjector.injectAuthRepository(instance, singletonCImpl.authRepositoryImplProvider.get());
      return instance;
    }
  }

  private static final class SingletonCImpl extends SmartToiletApp_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<FirebaseFirestore> provideFirebaseFirestoreProvider;

    private Provider<ToiletFirestoreSource> toiletFirestoreSourceProvider;

    private Provider<ToiletRepositoryImpl> toiletRepositoryImplProvider;

    private Provider<AuthRepositoryImpl> authRepositoryImplProvider;

    private Provider<CleaningLogFirestoreSource> cleaningLogFirestoreSourceProvider;

    private Provider<CleaningLogRepositoryImpl> cleaningLogRepositoryImplProvider;

    private Provider<AlertFirestoreSource> alertFirestoreSourceProvider;

    private Provider<AlertRepositoryImpl> alertRepositoryImplProvider;

    private Provider<ReportRepositoryImpl> reportRepositoryImplProvider;

    private Provider<FirebaseAuth> provideFirebaseAuthProvider;

    private Provider<DatabaseSeeder> databaseSeederProvider;

    private Provider<SensorSimulator> sensorSimulatorProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    private CreateAlertUseCase createAlertUseCase() {
      return new CreateAlertUseCase(alertRepositoryImplProvider.get(), new CalculateHygieneScoreUseCase());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.provideFirebaseFirestoreProvider = DoubleCheck.provider(new SwitchingProvider<FirebaseFirestore>(singletonCImpl, 2));
      this.toiletFirestoreSourceProvider = DoubleCheck.provider(new SwitchingProvider<ToiletFirestoreSource>(singletonCImpl, 1));
      this.toiletRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<ToiletRepositoryImpl>(singletonCImpl, 0));
      this.authRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<AuthRepositoryImpl>(singletonCImpl, 3));
      this.cleaningLogFirestoreSourceProvider = DoubleCheck.provider(new SwitchingProvider<CleaningLogFirestoreSource>(singletonCImpl, 6));
      this.cleaningLogRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<CleaningLogRepositoryImpl>(singletonCImpl, 5));
      this.alertFirestoreSourceProvider = DoubleCheck.provider(new SwitchingProvider<AlertFirestoreSource>(singletonCImpl, 8));
      this.alertRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<AlertRepositoryImpl>(singletonCImpl, 7));
      this.reportRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<ReportRepositoryImpl>(singletonCImpl, 4));
      this.provideFirebaseAuthProvider = DoubleCheck.provider(new SwitchingProvider<FirebaseAuth>(singletonCImpl, 10));
      this.databaseSeederProvider = DoubleCheck.provider(new SwitchingProvider<DatabaseSeeder>(singletonCImpl, 9));
      this.sensorSimulatorProvider = DoubleCheck.provider(new SwitchingProvider<SensorSimulator>(singletonCImpl, 11));
    }

    @Override
    public void injectSmartToiletApp(SmartToiletApp arg0) {
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return ImmutableSet.<Boolean>of();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.smarttoilet.app.data.repository.ToiletRepositoryImpl 
          return (T) new ToiletRepositoryImpl(singletonCImpl.toiletFirestoreSourceProvider.get());

          case 1: // com.smarttoilet.app.data.remote.firebase.firestore.ToiletFirestoreSource 
          return (T) new ToiletFirestoreSource(singletonCImpl.provideFirebaseFirestoreProvider.get());

          case 2: // com.google.firebase.firestore.FirebaseFirestore 
          return (T) AppModule_ProvideFirebaseFirestoreFactory.provideFirebaseFirestore();

          case 3: // com.smarttoilet.app.data.repository.AuthRepositoryImpl 
          return (T) new AuthRepositoryImpl();

          case 4: // com.smarttoilet.app.data.repository.ReportRepositoryImpl 
          return (T) new ReportRepositoryImpl(singletonCImpl.provideFirebaseFirestoreProvider.get(), singletonCImpl.cleaningLogRepositoryImplProvider.get(), singletonCImpl.alertRepositoryImplProvider.get());

          case 5: // com.smarttoilet.app.data.repository.CleaningLogRepositoryImpl 
          return (T) new CleaningLogRepositoryImpl(singletonCImpl.cleaningLogFirestoreSourceProvider.get());

          case 6: // com.smarttoilet.app.data.remote.firebase.firestore.CleaningLogFirestoreSource 
          return (T) new CleaningLogFirestoreSource(singletonCImpl.provideFirebaseFirestoreProvider.get());

          case 7: // com.smarttoilet.app.data.repository.AlertRepositoryImpl 
          return (T) new AlertRepositoryImpl(singletonCImpl.alertFirestoreSourceProvider.get());

          case 8: // com.smarttoilet.app.data.remote.firebase.firestore.AlertFirestoreSource 
          return (T) new AlertFirestoreSource(singletonCImpl.provideFirebaseFirestoreProvider.get());

          case 9: // com.smarttoilet.app.data.simulator.DatabaseSeeder 
          return (T) new DatabaseSeeder(singletonCImpl.provideFirebaseFirestoreProvider.get(), singletonCImpl.provideFirebaseAuthProvider.get());

          case 10: // com.google.firebase.auth.FirebaseAuth 
          return (T) AppModule_ProvideFirebaseAuthFactory.provideFirebaseAuth();

          case 11: // com.smarttoilet.app.data.simulator.SensorSimulator 
          return (T) new SensorSimulator(singletonCImpl.toiletRepositoryImplProvider.get(), new CalculateHygieneScoreUseCase(), singletonCImpl.createAlertUseCase());

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
