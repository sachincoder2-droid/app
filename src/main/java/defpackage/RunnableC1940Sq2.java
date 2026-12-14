package defpackage;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: Sq2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC1940Sq2 implements Runnable {
    public final long O;
    public final PowerManager.WakeLock P;
    public final FirebaseMessaging Q;

    public RunnableC1940Sq2(FirebaseMessaging firebaseMessaging, long j) {
        new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC0256Cl1("firebase-iid-executor"));
        this.Q = firebaseMessaging;
        this.O = j;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) firebaseMessaging.b.getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.P = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
    }

    public final boolean a() {
        ConnectivityManager connectivityManager = (ConnectivityManager) this.Q.b.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public final boolean b() throws IOException {
        try {
            return this.Q.a() != null;
        } catch (IOException e) {
            String message = e.getMessage();
            if ("SERVICE_NOT_AVAILABLE".equals(message) || "INTERNAL_SERVER_ERROR".equals(message) || "InternalServerError".equals(message)) {
                e.getMessage();
                return false;
            }
            if (e.getMessage() == null) {
                return false;
            }
            throw e;
        } catch (SecurityException unused) {
            return false;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5410k52 c5410k52I = C5410k52.i();
        FirebaseMessaging firebaseMessaging = this.Q;
        boolean zM = c5410k52I.m(firebaseMessaging.b);
        PowerManager.WakeLock wakeLock = this.P;
        if (zM) {
            wakeLock.acquire();
        }
        try {
            try {
                synchronized (firebaseMessaging) {
                    firebaseMessaging.i = true;
                }
                if (!firebaseMessaging.h.e()) {
                    synchronized (firebaseMessaging) {
                        firebaseMessaging.i = false;
                    }
                    if (C5410k52.i().m(firebaseMessaging.b)) {
                        wakeLock.release();
                        return;
                    }
                    return;
                }
                if (C5410k52.i().l(firebaseMessaging.b) && !a()) {
                    C1836Rq2 c1836Rq2 = new C1836Rq2();
                    c1836Rq2.c = this;
                    c1836Rq2.a();
                    if (C5410k52.i().m(firebaseMessaging.b)) {
                        wakeLock.release();
                        return;
                    }
                    return;
                }
                if (b()) {
                    synchronized (firebaseMessaging) {
                        firebaseMessaging.i = false;
                    }
                } else {
                    firebaseMessaging.g(this.O);
                }
                if (!C5410k52.i().m(firebaseMessaging.b)) {
                    return;
                }
                wakeLock.release();
            } catch (IOException e) {
                e.getMessage();
                synchronized (firebaseMessaging) {
                    firebaseMessaging.i = false;
                    if (!C5410k52.i().m(firebaseMessaging.b)) {
                    }
                }
            }
        } catch (Throwable th) {
            if (C5410k52.i().m(firebaseMessaging.b)) {
                wakeLock.release();
            }
            throw th;
        }
    }
}
