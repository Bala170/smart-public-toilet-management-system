package com.smarttoilet.app.domain.usecase.alert;

import com.smarttoilet.app.domain.repository.AlertRepository;
import com.smarttoilet.app.domain.usecase.hygiene.CalculateHygieneScoreUseCase;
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
public final class CreateAlertUseCase_Factory implements Factory<CreateAlertUseCase> {
  private final Provider<AlertRepository> alertRepositoryProvider;

  private final Provider<CalculateHygieneScoreUseCase> hygieneScoreUseCaseProvider;

  public CreateAlertUseCase_Factory(Provider<AlertRepository> alertRepositoryProvider,
      Provider<CalculateHygieneScoreUseCase> hygieneScoreUseCaseProvider) {
    this.alertRepositoryProvider = alertRepositoryProvider;
    this.hygieneScoreUseCaseProvider = hygieneScoreUseCaseProvider;
  }

  @Override
  public CreateAlertUseCase get() {
    return newInstance(alertRepositoryProvider.get(), hygieneScoreUseCaseProvider.get());
  }

  public static CreateAlertUseCase_Factory create(Provider<AlertRepository> alertRepositoryProvider,
      Provider<CalculateHygieneScoreUseCase> hygieneScoreUseCaseProvider) {
    return new CreateAlertUseCase_Factory(alertRepositoryProvider, hygieneScoreUseCaseProvider);
  }

  public static CreateAlertUseCase newInstance(AlertRepository alertRepository,
      CalculateHygieneScoreUseCase hygieneScoreUseCase) {
    return new CreateAlertUseCase(alertRepository, hygieneScoreUseCase);
  }
}
