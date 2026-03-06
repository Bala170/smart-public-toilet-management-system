package com.smarttoilet.app.domain.usecase.report;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class ExportCsvUseCase_Factory implements Factory<ExportCsvUseCase> {
  private final Provider<Context> contextProvider;

  public ExportCsvUseCase_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public ExportCsvUseCase get() {
    return newInstance(contextProvider.get());
  }

  public static ExportCsvUseCase_Factory create(Provider<Context> contextProvider) {
    return new ExportCsvUseCase_Factory(contextProvider);
  }

  public static ExportCsvUseCase newInstance(Context context) {
    return new ExportCsvUseCase(context);
  }
}
