package com.smarttoilet.app.data.remote.firebase;

import com.smarttoilet.app.domain.repository.AuthRepository;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class SmartToiletMessagingService_MembersInjector implements MembersInjector<SmartToiletMessagingService> {
  private final Provider<AuthRepository> authRepositoryProvider;

  public SmartToiletMessagingService_MembersInjector(
      Provider<AuthRepository> authRepositoryProvider) {
    this.authRepositoryProvider = authRepositoryProvider;
  }

  public static MembersInjector<SmartToiletMessagingService> create(
      Provider<AuthRepository> authRepositoryProvider) {
    return new SmartToiletMessagingService_MembersInjector(authRepositoryProvider);
  }

  @Override
  public void injectMembers(SmartToiletMessagingService instance) {
    injectAuthRepository(instance, authRepositoryProvider.get());
  }

  @InjectedFieldSignature("com.smarttoilet.app.data.remote.firebase.SmartToiletMessagingService.authRepository")
  public static void injectAuthRepository(SmartToiletMessagingService instance,
      AuthRepository authRepository) {
    instance.authRepository = authRepository;
  }
}
