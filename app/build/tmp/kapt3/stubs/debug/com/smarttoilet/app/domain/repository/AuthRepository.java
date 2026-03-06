package com.smarttoilet.app.domain.repository;

import com.smarttoilet.app.domain.model.Result;
import com.smarttoilet.app.domain.model.User;
import com.smarttoilet.app.domain.model.UserRole;

/**
 * Repository interface for authentication operations.
 * Implementation handles Firebase Auth and Firestore user profile reads.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00a6@\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH&J$\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u00a6@\u00a2\u0006\u0002\u0010\u000eJ\u000e\u0010\u000f\u001a\u00020\u0010H\u00a6@\u00a2\u0006\u0002\u0010\u0004J\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\n2\u0006\u0010\u0012\u001a\u00020\fH\u00a6@\u00a2\u0006\u0002\u0010\u0013\u00a8\u0006\u0014"}, d2 = {"Lcom/smarttoilet/app/domain/repository/AuthRepository;", "", "getCurrentUser", "Lcom/smarttoilet/app/domain/model/User;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCurrentUserRole", "Lcom/smarttoilet/app/domain/model/UserRole;", "isAuthenticated", "", "login", "Lcom/smarttoilet/app/domain/model/Result;", "email", "", "password", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logout", "", "updateFcmToken", "token", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface AuthRepository {
    
    /**
     * Sign in with email and password.
     * Returns the authenticated User with role information.
     */
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object login(@org.jetbrains.annotations.NotNull()
    java.lang.String email, @org.jetbrains.annotations.NotNull()
    java.lang.String password, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.smarttoilet.app.domain.model.Result<com.smarttoilet.app.domain.model.User>> $completion);
    
    /**
     * Sign out the current user and clear local caches.
     */
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object logout(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    /**
     * Get the currently authenticated user's profile.
     * Returns null if not authenticated.
     */
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCurrentUser(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.smarttoilet.app.domain.model.User> $completion);
    
    /**
     * Get the role of the currently authenticated user.
     * Reads from Firestore user document.
     */
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCurrentUserRole(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.smarttoilet.app.domain.model.UserRole> $completion);
    
    /**
     * Check if a user is currently authenticated.
     */
    public abstract boolean isAuthenticated();
    
    /**
     * Update the FCM token for the current user in Firestore.
     */
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateFcmToken(@org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.smarttoilet.app.domain.model.Result<kotlin.Unit>> $completion);
}