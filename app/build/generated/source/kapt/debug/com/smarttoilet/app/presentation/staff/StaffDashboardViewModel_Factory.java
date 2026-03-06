package com.smarttoilet.app.presentation.staff;

import com.smarttoilet.app.domain.repository.AlertRepository;
import com.smarttoilet.app.domain.repository.AuthRepository;
import com.smarttoilet.app.domain.usecase.toilet.GetAssignedToiletsUseCase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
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
public final class StaffDashboardViewModel_Factory implements Factory<StaffDashboardViewModel> {
  private final Provider<GetAssignedToiletsUseCase> getAssignedToiletsUseCaseProvider;

  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<AlertRepository> alertRepositoryProvider;

  public StaffDashboardViewModel_Factory(
      Provider<GetAssignedToiletsUseCase> getAssignedToiletsUseCaseProvider,
      Provider<AuthRepository> authRepositoryProvider,
      Provider<AlertRepository> alertRepositoryProvider) {
    this.getAssignedToiletsUseCaseProvider = getAssignedToiletsUseCaseProvider;
    this.authRepositoryProvider = authRepositoryProvider;
    this.alertRepositoryProvider = alertRepositoryProvider;
  }

  @Override
  public StaffDashboardViewModel get() {
    return newInstance(getAssignedToiletsUseCaseProvider.get(), authRepositoryProvider.get(), alertRepositoryProvider.get());
  }

  public static StaffDashboardViewModel_Factory create(
      Provider<GetAssignedToiletsUseCase> getAssignedToiletsUseCaseProvider,
      Provider<AuthRepository> authRepositoryProvider,
      Provider<AlertRepository> alertRepositoryProvider) {
    return new StaffDashboardViewModel_Factory(getAssignedToiletsUseCaseProvider, authRepositoryProvider, alertRepositoryProvider);
  }

  public static StaffDashboardViewModel newInstance(
      GetAssignedToiletsUseCase getAssignedToiletsUseCase, AuthRepository authRepository,
      AlertRepository alertRepository) {
    return new StaffDashboardViewModel(getAssignedToiletsUseCase, authRepository, alertRepository);
  }
}
