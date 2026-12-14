package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class TI0 implements InterfaceC2877ad1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ InterfaceC2877ad1 b;
    public final /* synthetic */ XI0 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ InterfaceC2877ad1 e;

    public /* synthetic */ TI0(InterfaceC2877ad1 interfaceC2877ad1, XI0 xi0, int i, InterfaceC2877ad1 interfaceC2877ad2, int i2) {
        this.a = i2;
        this.c = xi0;
        this.d = i;
        this.e = interfaceC2877ad2;
        this.b = interfaceC2877ad1;
    }

    @Override // defpackage.InterfaceC2877ad1
    public final int a() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b.a();
    }

    @Override // defpackage.InterfaceC2877ad1
    public final int b() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b.b();
    }

    @Override // defpackage.InterfaceC2877ad1
    public final Map c() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b.c();
    }

    @Override // defpackage.InterfaceC2877ad1
    public final void d() {
        boolean z;
        switch (this.a) {
            case 0:
                int i = this.d;
                XI0 xi0 = this.c;
                xi0.S = i;
                this.e.d();
                Iterator it = xi0.Z.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key = entry.getKey();
                    InterfaceC3998eo2 interfaceC3998eo2 = (InterfaceC3998eo2) entry.getValue();
                    int iK = xi0.a0.k(key);
                    if (iK < 0 || iK >= xi0.S) {
                        interfaceC3998eo2.a();
                        z = true;
                    } else {
                        z = false;
                    }
                    if (Boolean.valueOf(z).booleanValue()) {
                        it.remove();
                    }
                }
                break;
            default:
                XI0 xi1 = this.c;
                xi1.R = this.d;
                this.e.d();
                xi1.a(xi1.R);
                break;
        }
    }

    @Override // defpackage.InterfaceC2877ad1
    public final InterfaceC0139Bi0 e() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b.e();
    }
}
