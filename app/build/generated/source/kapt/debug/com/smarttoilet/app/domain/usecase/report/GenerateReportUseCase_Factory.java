package com.smarttoilet.app.domain.usecase.report;

import com.smarttoilet.app.domain.repository.AlertRepository;
import com.smarttoilet.app.domain.repository.CleaningLogRepository;
import com.smarttoilet.app.domain.repository.ReportRepository;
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
public final class GenerateReportUseCase_Factory implements Factory<GenerateReportUseCase> {
  private final Provider<ReportRepository> reportRepositoryProvider;

  private final Provider<CleaningLogRepository> cleaningLogRepositoryProvider;

  private final Provider<AlertRepository> alertRepositoryProvider;

  public GenerateReportUseCase_Factory(Provider<ReportRepository> reportRepositoryProvider,
      Provider<CleaningLogRepository> cleaningLogRepositoryProvider,
      Provider<AlertRepository> alertRepositoryProvider) {
    this.reportRepositoryProvider = reportRepositoryProvider;
    this.cleaningLogRepositoryProvider = cleaningLogRepositoryProvider;
    this.alertRepositoryProvider = alertRepositoryProvider;
  }

  @Override
  public GenerateReportUseCase get() {
    return newInstance(reportRepositoryProvider.get(), cleaningLogRepositoryProvider.get(), alertRepositoryProvider.get());
  }

  public static GenerateReportUseCase_Factory create(
      Provider<ReportRepository> reportRepositoryProvider,
      Provider<CleaningLogRepository> cleaningLogRepositoryProvider,
      Provider<AlertRepository> alertRepositoryProvider) {
    return new GenerateReportUseCase_Factory(reportRepositoryProvider, cleaningLogRepositoryProvider, alertRepositoryProvider);
  }

  public static GenerateReportUseCase newInstance(ReportRepository reportRepository,
      CleaningLogRepository cleaningLogRepository, AlertRepository alertRepository) {
    return new GenerateReportUseCase(reportRepository, cleaningLogRepository, alertRepository);
  }
}
