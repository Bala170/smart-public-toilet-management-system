package com.smarttoilet.app.data.repository;

import com.smarttoilet.app.data.remote.firebase.firestore.ToiletFirestoreSource;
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
public final class ToiletRepositoryImpl_Factory implements Factory<ToiletRepositoryImpl> {
  private final Provider<ToiletFirestoreSource> toiletSourceProvider;

  public ToiletRepositoryImpl_Factory(Provider<ToiletFirestoreSource> toiletSourceProvider) {
    this.toiletSourceProvider = toiletSourceProvider;
  }

  @Override
  public ToiletRepositoryImpl get() {
    return newInstance(toiletSourceProvider.get());
  }

  public static ToiletRepositoryImpl_Factory create(
      Provider<ToiletFirestoreSource> toiletSourceProvider) {
    return new ToiletRepositoryImpl_Factory(toiletSourceProvider);
  }

  public static ToiletRepositoryImpl newInstance(ToiletFirestoreSource toiletSource) {
    return new ToiletRepositoryImpl(toiletSource);
  }
}
