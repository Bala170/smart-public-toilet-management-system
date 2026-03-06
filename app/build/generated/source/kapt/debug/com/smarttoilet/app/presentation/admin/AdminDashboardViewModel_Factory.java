package com.smarttoilet.app.presentation.admin;

import com.smarttoilet.app.data.simulator.DatabaseSeeder;
import com.smarttoilet.app.data.simulator.SensorSimulator;
import com.smarttoilet.app.domain.repository.AlertRepository;
import com.smarttoilet.app.domain.repository.AuthRepository;
import com.smarttoilet.app.domain.usecase.auth.GetCurrentUserUseCase;
import com.smarttoilet.app.domain.usecase.report.ExportCsvUseCase;
import com.smarttoilet.app.domain.usecase.report.ExportPdfUseCase;
import com.smarttoilet.app.domain.usecase.report.GenerateReportUseCase;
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
public final class AdminDashboardViewModel_Factory implements Factory<AdminDashboardViewModel> {
  private final Provider<GetAllToiletsUseCase> getAllToiletsUseCaseProvider;

  private final Provider<GetCurrentUserUseCase> getCurrentUserUseCaseProvider;

  private final Provider<GenerateReportUseCase> generateReportUseCaseProvider;

  private final Provider<ExportPdfUseCase> exportPdfUseCaseProvider;

  private final Provider<ExportCsvUseCase> exportCsvUseCaseProvider;

  private final Provider<AlertRepository> alertRepositoryProvider;

  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<DatabaseSeeder> databaseSeederProvider;

  private final Provider<SensorSimulator> sensorSimulatorProvider;

  public AdminDashboardViewModel_Factory(
      Provider<GetAllToiletsUseCase> getAllToiletsUseCaseProvider,
      Provider<GetCurrentUserUseCase> getCurrentUserUseCaseProvider,
      Provider<GenerateReportUseCase> generateReportUseCaseProvider,
      Provider<ExportPdfUseCase> exportPdfUseCaseProvider,
      Provider<ExportCsvUseCase> exportCsvUseCaseProvider,
      Provider<AlertRepository> alertRepositoryProvider,
      Provider<AuthRepository> authRepositoryProvider,
      Provider<DatabaseSeeder> databaseSeederProvider,
      Provider<SensorSimulator> sensorSimulatorProvider) {
    this.getAllToiletsUseCaseProvider = getAllToiletsUseCaseProvider;
    this.getCurrentUserUseCaseProvider = getCurrentUserUseCaseProvider;
    this.generateReportUseCaseProvider = generateReportUseCaseProvider;
    this.exportPdfUseCaseProvider = exportPdfUseCaseProvider;
    this.exportCsvUseCaseProvider = exportCsvUseCaseProvider;
    this.alertRepositoryProvider = alertRepositoryProvider;
    this.authRepositoryProvider = authRepositoryProvider;
    this.databaseSeederProvider = databaseSeederProvider;
    this.sensorSimulatorProvider = sensorSimulatorProvider;
  }

  @Override
  public AdminDashboardViewModel get() {
    return newInstance(getAllToiletsUseCaseProvider.get(), getCurrentUserUseCaseProvider.get(), generateReportUseCaseProvider.get(), exportPdfUseCaseProvider.get(), exportCsvUseCaseProvider.get(), alertRepositoryProvider.get(), authRepositoryProvider.get(), databaseSeederProvider.get(), sensorSimulatorProvider.get());
  }

  public static AdminDashboardViewModel_Factory create(
      Provider<GetAllToiletsUseCase> getAllToiletsUseCaseProvider,
      Provider<GetCurrentUserUseCase> getCurrentUserUseCaseProvider,
      Provider<GenerateReportUseCase> generateReportUseCaseProvider,
      Provider<ExportPdfUseCase> exportPdfUseCaseProvider,
      Provider<ExportCsvUseCase> exportCsvUseCaseProvider,
      Provider<AlertRepository> alertRepositoryProvider,
      Provider<AuthRepository> authRepositoryProvider,
      Provider<DatabaseSeeder> databaseSeederProvider,
      Provider<SensorSimulator> sensorSimulatorProvider) {
    return new AdminDashboardViewModel_Factory(getAllToiletsUseCaseProvider, getCurrentUserUseCaseProvider, generateReportUseCaseProvider, exportPdfUseCaseProvider, exportCsvUseCaseProvider, alertRepositoryProvider, authRepositoryProvider, databaseSeederProvider, sensorSimulatorProvider);
  }

  public static AdminDashboardViewModel newInstance(GetAllToiletsUseCase getAllToiletsUseCase,
      GetCurrentUserUseCase getCurrentUserUseCase, GenerateReportUseCase generateReportUseCase,
      ExportPdfUseCase exportPdfUseCase, ExportCsvUseCase exportCsvUseCase,
      AlertRepository alertRepository, AuthRepository authRepository, DatabaseSeeder databaseSeeder,
      SensorSimulator sensorSimulator) {
    return new AdminDashboardViewModel(getAllToiletsUseCase, getCurrentUserUseCase, generateReportUseCase, exportPdfUseCase, exportCsvUseCase, alertRepository, authRepository, databaseSeeder, sensorSimulator);
  }
}
