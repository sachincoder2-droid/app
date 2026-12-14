package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.SharedPreferences;
import com.getmaya.android.core.MayaForegroundService;
import com.getmaya.android.scheduled.TaskAlarmReceiver;
import java.io.File;
import java.security.KeyStore;
import java.util.Collections;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UX implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ long P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    public /* synthetic */ UX(C4419gO0 c4419gO0, C3229bx c3229bx) {
        this.O = 0;
        this.Q = c4419gO0;
        this.R = c3229bx;
        this.P = 5000L;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00e5 A[Catch: all -> 0x00e8, PHI: r0
  0x00e5: PHI (r0v17 java.security.KeyStore) = (r0v18 java.security.KeyStore), (r0v20 java.security.KeyStore) binds: [B:36:0x00f7, B:32:0x00e3] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #4 {all -> 0x00e8, blocks: (B:31:0x00d8, B:33:0x00e5, B:35:0x00ec, B:23:0x009b, B:28:0x00b3, B:30:0x00bb, B:27:0x00a2), top: B:73:0x009b, inners: #1, #6 }] */
    @Override // java.lang.Runnable
    public final void run() {
        Object nu1;
        C3847eF0 c3847eF0;
        KeyStore keyStore;
        boolean z = true;
        switch (this.O) {
            case 0:
                InterfaceFutureC7364rO0 interfaceFutureC7364rO0 = (InterfaceFutureC7364rO0) this.Q;
                if (interfaceFutureC7364rO0.isDone()) {
                    return;
                }
                ((C3229bx) this.R).c(new TimeoutException("Cannot complete surfaceList within " + this.P));
                interfaceFutureC7364rO0.cancel(true);
                return;
            case 1:
                Context context = (Context) this.Q;
                SharedPreferences sharedPreferences = (SharedPreferences) this.R;
                long j = this.P;
                try {
                    TR trQ = TR.f.q(context);
                    FC0 fc0 = FC0.Q;
                    synchronized (trQ.d) {
                        if (AbstractC5580ki3.b(trQ.m()).b) {
                            trQ.d(fc0, "", false, false, "review_cleared");
                        } else {
                            z = false;
                        }
                    }
                    nu1 = Boolean.valueOf(z);
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                if (OU1.a(nu1) == null) {
                    boolean zBooleanValue = ((Boolean) nu1).booleanValue();
                    try {
                        sharedPreferences.edit().putLong("review_cleared_applied", j).commit();
                        break;
                    } catch (Throwable unused) {
                    }
                    if (zBooleanValue) {
                        AbstractC3806e6.c("[intimacy] REVIEW_CLEARED hold lifted by the owner");
                        try {
                            C4561gv1.g.g(context).a(new C3223bv1(System.currentTimeMillis(), "intimacy", "REVIEW_CLEARED", Boolean.TRUE, Collections.singletonMap("stamp", String.valueOf(j)), 16));
                            return;
                        } catch (Throwable unused2) {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 2:
                byte[] bArr = (byte[]) this.Q;
                long j2 = this.P;
                InterfaceC4414gN interfaceC4414gN = (InterfaceC4414gN) this.R;
                AtomicBoolean atomicBoolean = C5185jF0.c;
                C5185jF0 c5185jF0 = C5185jF0.a;
                try {
                    try {
                        c3847eF0 = C5185jF0.c(bArr, j2);
                        break;
                    } catch (Throwable unused3) {
                    }
                } catch (Throwable th2) {
                    try {
                        c3847eF0 = new C3847eF0("keygen_failed", null, Ub3.f(th2), C5185jF0.e(j2));
                    } catch (Throwable unused4) {
                        keyStore = KeyStore.getInstance("AndroidKeyStore");
                        keyStore.load(null);
                        if (keyStore.containsAlias("maya_key_attest")) {
                            keyStore.deleteEntry("maya_key_attest");
                        }
                    }
                    break;
                }
                if (!((C4682hN) interfaceC4414gN).j0(c3847eF0)) {
                    File file = AbstractC3806e6.a;
                    AbstractC3806e6.c("ATTEST keystore returned late result=" + c3847eF0.a + " ms=" + c3847eF0.d);
                    break;
                }
                keyStore = KeyStore.getInstance("AndroidKeyStore");
                keyStore.load(null);
                if (keyStore.containsAlias("maya_key_attest")) {
                    keyStore.deleteEntry("maya_key_attest");
                    break;
                }
                atomicBoolean.set(false);
                return;
            default:
                Context context2 = (Context) this.Q;
                long j3 = this.P;
                BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) this.R;
                int i = TaskAlarmReceiver.a;
                try {
                    try {
                        C7409rZ1 c7409rZ1E = AbstractC8909x83.e(j3, context2);
                        if (c7409rZ1E == null) {
                            File file2 = AbstractC3806e6.a;
                            AbstractC3806e6.c("TASK alarm id=" + j3 + ": gone or cancelled, nothing run");
                        } else {
                            GD0 gd0 = MayaForegroundService.T5;
                            long j4 = c7409rZ1E.a;
                            MayaForegroundService mayaForegroundService = MayaForegroundService.z6;
                            if (mayaForegroundService == null) {
                                G83.k(context2, c7409rZ1E);
                            } else {
                                AbstractC5030if3.f(mayaForegroundService.O, null, 0, new C5389k11(j4, null, mayaForegroundService), 3);
                            }
                        }
                        break;
                    } catch (Exception e) {
                        File file3 = AbstractC3806e6.a;
                        AbstractC3806e6.c("TASK alarm id=" + j3 + " failed: " + e.getClass().getSimpleName() + ": " + e.getMessage());
                    }
                    return;
                } finally {
                    pendingResult.finish();
                }
        }
    }

    public /* synthetic */ UX(Context context, SharedPreferences sharedPreferences, long j) {
        this.O = 1;
        this.Q = context;
        this.R = sharedPreferences;
        this.P = j;
    }

    public /* synthetic */ UX(Object obj, long j, Object obj2, int i) {
        this.O = i;
        this.Q = obj;
        this.P = j;
        this.R = obj2;
    }
}
