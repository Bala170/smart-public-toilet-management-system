package com.smarttoilet.app.domain.usecase.cleaning;

import com.smarttoilet.app.domain.repository.AlertRepository;
import com.smarttoilet.app.domain.repository.CleaningLogRepository;
import com.smarttoilet.app.domain.repository.ToiletRepository;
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
public final class MarkAsCleanedUseCase_Factory implements Factory<MarkAsCleanedUseCase> {
  private final Provider<ToiletRepository> toiletRepositoryProvider;

  private final Provider<CleaningLogRepository> cleaningLogRepositoryProvider;

  private final Provider<AlertRepository> alertRepositoryProvider;

  public MarkAsCleanedUseCase_Factory(Provider<ToiletRepository> toiletRepositoryProvider,
      Provider<CleaningLogRepository> cleaningLogRepositoryProvider,
      Provider<AlertRepository> alertRepositoryProvider) {
    this.toiletRepositoryProvider = toiletRepositoryProvider;
    this.cleaningLogRepositoryProvider = cleaningLogRepositoryProvider;
    this.alertRepositoryProvider = alertRepositoryProvider;
  }

  @Override
  public MarkAsCleanedUseCase get() {
    return newInstance(toiletRepositoryProvider.get(), cleaningLogRepositoryProvider.get(), alertRepositoryProvider.get());
  }

  public static MarkAsCleanedUseCase_Factory create(
      Provider<ToiletRepository> toiletRepositoryProvider,
      Provider<CleaningLogRepository> cleaningLogRepositoryProvider,
      Provider<AlertRepository> alertRepositoryProvider) {
    return new MarkAsCleanedUseCase_Factory(toiletRepositoryProvider, cleaningLogRepositoryProvider, alertRepositoryProvider);
  }

  public static MarkAsCleanedUseCase newInstance(ToiletRepository toiletRepository,
      CleaningLogRepository cleaningLogRepository, AlertRepository alertRepository) {
    return new MarkAsCleanedUseCase(toiletRepository, cleaningLogRepository, alertRepository);
  }
}
