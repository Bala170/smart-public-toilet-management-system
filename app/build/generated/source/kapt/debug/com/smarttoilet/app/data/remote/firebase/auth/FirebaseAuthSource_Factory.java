package com.smarttoilet.app.data.remote.firebase.auth;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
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
public final class FirebaseAuthSource_Factory implements Factory<FirebaseAuthSource> {
  private final Provider<FirebaseAuth> firebaseAuthProvider;

  private final Provider<FirebaseFirestore> firestoreProvider;

  public FirebaseAuthSource_Factory(Provider<FirebaseAuth> firebaseAuthProvider,
      Provider<FirebaseFirestore> firestoreProvider) {
    this.firebaseAuthProvider = firebaseAuthProvider;
    this.firestoreProvider = firestoreProvider;
  }

  @Override
  public FirebaseAuthSource get() {
    return newInstance(firebaseAuthProvider.get(), firestoreProvider.get());
  }

  public static FirebaseAuthSource_Factory create(Provider<FirebaseAuth> firebaseAuthProvider,
      Provider<FirebaseFirestore> firestoreProvider) {
    return new FirebaseAuthSource_Factory(firebaseAuthProvider, firestoreProvider);
  }

  public static FirebaseAuthSource newInstance(FirebaseAuth firebaseAuth,
      FirebaseFirestore firestore) {
    return new FirebaseAuthSource(firebaseAuth, firestore);
  }
}
