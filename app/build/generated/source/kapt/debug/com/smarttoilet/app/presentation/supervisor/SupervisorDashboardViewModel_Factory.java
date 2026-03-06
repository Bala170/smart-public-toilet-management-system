package com.smarttoilet.app.presentation.supervisor;

import com.smarttoilet.app.domain.repository.AlertRepository;
import com.smarttoilet.app.domain.repository.AuthRepository;
import com.smarttoilet.app.domain.usecase.auth.GetCurrentUserUseCase;
import com.smarttoilet.app.domain.usecase.toilet.GetAllToiletsUseCase;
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
public final class SupervisorDashboardViewModel_Factory implements Factory<SupervisorDashboardViewModel> {
  private final Provider<GetAllToiletsUseCase> getAllToiletsUseCaseProvider;

  private final Provider<GetCurrentUserUseCase> getCurrentUserUseCaseProvider;

  private final Provider<AlertRepository> alertRepositoryProvider;

  private final Provider<AuthRepository> authRepositoryProvider;

  public SupervisorDashboardViewModel_Factory(
      Provider<GetAllToiletsUseCase> getAllToiletsUseCaseProvider,
      Provider<GetCurrentUserUseCase> getCurrentUserUseCaseProvider,
      Provider<AlertRepository> alertRepositoryProvider,
      Provider<AuthRepository> authRepositoryProvider) {
    this.getAllToiletsUseCaseProvider = getAllToiletsUseCaseProvider;
    this.getCurrentUserUseCaseProvider = getCurrentUserUseCaseProvider;
    this.alertRepositoryProvider = alertRepositoryProvider;
    this.authRepositoryProvider = authRepositoryProvider;
  }

  @Override
  public SupervisorDashboardViewModel get() {
    return newInstance(getAllToiletsUseCaseProvider.get(), getCurrentUserUseCaseProvider.get(), alertRepositoryProvider.get(), authRepositoryProvider.get());
  }

  public static SupervisorDashboardViewModel_Factory create(
      Provider<GetAllToiletsUseCase> getAllToiletsUseCaseProvider,
      Provider<GetCurrentUserUseCase> getCurrentUserUseCaseProvider,
      Provider<AlertRepository> alertRepositoryProvider,
      Provider<AuthRepository> authRepositoryProvider) {
    return new SupervisorDashboardViewModel_Factory(getAllToiletsUseCaseProvider, getCurrentUserUseCaseProvider, alertRepositoryProvider, authRepositoryProvider);
  }

  public static SupervisorDashboardViewModel newInstance(GetAllToiletsUseCase getAllToiletsUseCase,
      GetCurrentUserUseCase getCurrentUserUseCase, AlertRepository alertRepository,
      AuthRepository authRepository) {
    return new SupervisorDashboardViewModel(getAllToiletsUseCase, getCurrentUserUseCase, alertRepository, authRepository);
  }
}
