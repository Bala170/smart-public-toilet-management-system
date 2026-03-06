package com.smarttoilet.app.data.simulator;

import com.smarttoilet.app.domain.repository.ToiletRepository;
import com.smarttoilet.app.domain.usecase.alert.CreateAlertUseCase;
import com.smarttoilet.app.domain.usecase.hygiene.CalculateHygieneScoreUseCase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class SensorSimulator_Factory implements Factory<SensorSimulator> {
  private final Provider<ToiletRepository> toiletRepositoryProvider;

  private final Provider<CalculateHygieneScoreUseCase> calculateHygieneScoreUseCaseProvider;

  private final Provider<CreateAlertUseCase> createAlertUseCaseProvider;

  public SensorSimulator_Factory(Provider<ToiletRepository> toiletRepositoryProvider,
      Provider<CalculateHygieneScoreUseCase> calculateHygieneScoreUseCaseProvider,
      Provider<CreateAlertUseCase> createAlertUseCaseProvider) {
    this.toiletRepositoryProvider = toiletRepositoryProvider;
    this.calculateHygieneScoreUseCaseProvider = calculateHygieneScoreUseCaseProvider;
    this.createAlertUseCaseProvider = createAlertUseCaseProvider;
  }

  @Override
  public SensorSimulator get() {
    return newInstance(toiletRepositoryProvider.get(), calculateHygieneScoreUseCaseProvider.get(), createAlertUseCaseProvider.get());
  }

  public static SensorSimulator_Factory create(Provider<ToiletRepository> toiletRepositoryProvider,
      Provider<CalculateHygieneScoreUseCase> calculateHygieneScoreUseCaseProvider,
      Provider<CreateAlertUseCase> createAlertUseCaseProvider) {
    return new SensorSimulator_Factory(toiletRepositoryProvider, calculateHygieneScoreUseCaseProvider, createAlertUseCaseProvider);
  }

  public static SensorSimulator newInstance(ToiletRepository toiletRepository,
      CalculateHygieneScoreUseCase calculateHygieneScoreUseCase,
      CreateAlertUseCase createAlertUseCase) {
    return new SensorSimulator(toiletRepository, calculateHygieneScoreUseCase, createAlertUseCase);
  }
}
