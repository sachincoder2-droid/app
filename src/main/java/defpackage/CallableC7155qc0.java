package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import java.util.ArrayDeque;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: qc0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CallableC7155qc0 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Cloneable c;

    public /* synthetic */ CallableC7155qc0(Object obj, Cloneable cloneable, int i) {
        this.a = i;
        this.b = obj;
        this.c = cloneable;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String str;
        ServiceInfo serviceInfo;
        String str2;
        int i;
        switch (this.a) {
            case 0:
                Context context = (Context) this.b;
                Intent intent = (Intent) this.c;
                C5410k52 c5410k52I = C5410k52.i();
                ((ArrayDeque) c5410k52I.R).offer(intent);
                Intent intent2 = new Intent("com.google.firebase.MESSAGING_EVENT");
                intent2.setPackage(context.getPackageName());
                synchronized (c5410k52I) {
                    try {
                        str = (String) c5410k52I.O;
                        if (str == null) {
                            ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(intent2, 0);
                            if (resolveInfoResolveService == null || (serviceInfo = resolveInfoResolveService.serviceInfo) == null || !context.getPackageName().equals(serviceInfo.packageName) || (str2 = serviceInfo.name) == null) {
                                str = null;
                            } else {
                                if (str2.startsWith(".")) {
                                    c5410k52I.O = context.getPackageName() + serviceInfo.name;
                                } else {
                                    c5410k52I.O = serviceInfo.name;
                                }
                                str = (String) c5410k52I.O;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (str != null) {
                    intent2.setClassName(context.getPackageName(), str);
                }
                try {
                    i = (c5410k52I.m(context) ? AbstractC6571oQ2.c(context, intent2) : context.startService(intent2)) == null ? 404 : -1;
                } catch (IllegalStateException e) {
                    e.toString();
                    i = 402;
                } catch (SecurityException unused) {
                    i = 401;
                }
                return Integer.valueOf(i);
            default:
                return ((AO2) this.b).u(0, "early", (byte[]) this.c);
        }
    }
}
