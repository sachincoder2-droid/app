package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: Cs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0282Cs {
    public final C8266uk1 a;

    public C0282Cs(int i) {
        switch (i) {
            case 1:
                this.a = new C8266uk1(new C9350yn1[16]);
                break;
            default:
                this.a = new C8266uk1(new TS[16]);
                break;
        }
    }

    public boolean a(C9252yR0 c9252yR0, InterfaceC7876tI0 interfaceC7876tI0, C7416rb c7416rb, boolean z) {
        C8266uk1 c8266uk1 = this.a;
        int i = c8266uk1.Q;
        if (i <= 0) {
            return false;
        }
        Object[] objArr = c8266uk1.O;
        int i2 = 0;
        boolean z2 = false;
        do {
            z2 = ((C9350yn1) objArr[i2]).a(c9252yR0, interfaceC7876tI0, c7416rb, z) || z2;
            i2++;
        } while (i2 < i);
        return z2;
    }

    public void b(CancellationException cancellationException) {
        C8266uk1 c8266uk1 = this.a;
        int i = c8266uk1.Q;
        InterfaceC2077Tz[] interfaceC2077TzArr = new InterfaceC2077Tz[i];
        for (int i2 = 0; i2 < i; i2++) {
            interfaceC2077TzArr[i2] = ((TS) c8266uk1.O[i2]).b;
        }
        for (int i3 = 0; i3 < i; i3++) {
            interfaceC2077TzArr[i3].o(cancellationException);
        }
        if (!c8266uk1.l()) {
            throw new IllegalStateException("uncancelled requests present".toString());
        }
    }

    public void c(C7416rb c7416rb) {
        C8266uk1 c8266uk1 = this.a;
        int i = c8266uk1.Q;
        while (true) {
            i--;
            if (-1 >= i) {
                return;
            }
            if (((C9350yn1) c8266uk1.O[i]).c.a == 0) {
                c8266uk1.o(i);
            }
        }
    }

    public void d() {
        int i = 0;
        while (true) {
            C8266uk1 c8266uk1 = this.a;
            if (i >= c8266uk1.Q) {
                return;
            }
            C9350yn1 c9350yn1 = (C9350yn1) c8266uk1.O[i];
            if (c9350yn1.b.a0) {
                i++;
                c9350yn1.d();
            } else {
                c9350yn1.f();
                c8266uk1.o(i);
            }
        }
    }

    public void e() {
        C8266uk1 c8266uk1 = this.a;
        int i = 0;
        int i2 = new ZB0(0, c8266uk1.Q - 1, 1).P;
        if (i2 >= 0) {
            while (true) {
                ((TS) c8266uk1.O[i]).b.l(UG2.a);
                if (i == i2) {
                    break;
                } else {
                    i++;
                }
            }
        }
        c8266uk1.h();
    }
}
