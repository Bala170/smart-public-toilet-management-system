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
public final class ExportPdfUseCase_Factory implements Factory<ExportPdfUseCase> {
  private final Provider<Context> contextProvider;

  public ExportPdfUseCase_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public ExportPdfUseCase get() {
    return newInstance(contextProvider.get());
  }

  public static ExportPdfUseCase_Factory create(Provider<Context> contextProvider) {
    return new ExportPdfUseCase_Factory(contextProvider);
  }

  public static ExportPdfUseCase newInstance(Context context) {
    return new ExportPdfUseCase(context);
  }
}
