package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: pN0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6825pN0 {
    public AtomicReference a = new AtomicReference(null);
    public final boolean b = true;
    public C4745hc0 c = new C4745hc0();
    public EnumC3344cN0 d;
    public final WeakReference e;
    public int f;
    public boolean g;
    public boolean h;
    public final ArrayList i;
    public final C2544Yl2 j;

    public C6825pN0(InterfaceC6289nN0 interfaceC6289nN0) {
        EnumC3344cN0 enumC3344cN0 = EnumC3344cN0.P;
        this.d = enumC3344cN0;
        this.i = new ArrayList();
        this.e = new WeakReference(interfaceC6289nN0);
        this.j = U63.a(enumC3344cN0);
    }

    public final void a(InterfaceC6021mN0 interfaceC6021mN0) {
        InterfaceC5485kN0 c9543zX;
        InterfaceC6289nN0 interfaceC6289nN0;
        EnumC3077bN0 enumC3077bN0;
        ArrayList arrayList = this.i;
        int i = 2;
        int i2 = 0;
        c("addObserver");
        EnumC3344cN0 enumC3344cN0 = this.d;
        EnumC3344cN0 enumC3344cN1 = EnumC3344cN0.O;
        if (enumC3344cN0 != enumC3344cN1) {
            enumC3344cN1 = EnumC3344cN0.P;
        }
        C6557oN0 c6557oN0 = new C6557oN0();
        HashMap map = AbstractC7360rN0.a;
        boolean z = interfaceC6021mN0 instanceof InterfaceC5485kN0;
        boolean z2 = interfaceC6021mN0 instanceof InterfaceC9007xX;
        Object obj = null;
        if (z && z2) {
            c9543zX = new C9543zX(i2, (InterfaceC9007xX) interfaceC6021mN0, (InterfaceC5485kN0) interfaceC6021mN0);
        } else if (z2) {
            c9543zX = new C9543zX(i2, (InterfaceC9007xX) interfaceC6021mN0, obj);
        } else if (z) {
            c9543zX = (InterfaceC5485kN0) interfaceC6021mN0;
        } else {
            Class<?> cls = interfaceC6021mN0.getClass();
            if (AbstractC7360rN0.b(cls) == 2) {
                List list = (List) AbstractC7360rN0.b.get(cls);
                if (list.size() == 1) {
                    AbstractC7360rN0.a((Constructor) list.get(0), interfaceC6021mN0);
                    throw null;
                }
                int size = list.size();
                InterfaceC0563Fk0[] interfaceC0563Fk0Arr = new InterfaceC0563Fk0[size];
                if (size > 0) {
                    AbstractC7360rN0.a((Constructor) list.get(0), interfaceC6021mN0);
                    throw null;
                }
                c9543zX = new C6030mP1(interfaceC0563Fk0Arr, i);
            } else {
                c9543zX = new C9543zX(interfaceC6021mN0);
            }
        }
        c6557oN0.b = c9543zX;
        c6557oN0.a = enumC3344cN1;
        if (((C6557oN0) this.c.f(interfaceC6021mN0, c6557oN0)) == null && (interfaceC6289nN0 = (InterfaceC6289nN0) this.e.get()) != null) {
            i2 = (this.f != 0 || this.g) ? 1 : 0;
            EnumC3344cN0 enumC3344cN0B = b(interfaceC6021mN0);
            this.f++;
            while (c6557oN0.a.compareTo(enumC3344cN0B) < 0 && this.c.S.containsKey(interfaceC6021mN0)) {
                arrayList.add(c6557oN0.a);
                ZM0 zm0 = EnumC3077bN0.Companion;
                EnumC3344cN0 enumC3344cN2 = c6557oN0.a;
                zm0.getClass();
                int iOrdinal = enumC3344cN2.ordinal();
                if (iOrdinal == 1) {
                    enumC3077bN0 = EnumC3077bN0.ON_CREATE;
                } else if (iOrdinal != 2) {
                    enumC3077bN0 = iOrdinal != 3 ? null : EnumC3077bN0.ON_RESUME;
                } else {
                    enumC3077bN0 = EnumC3077bN0.ON_START;
                }
                if (enumC3077bN0 == null) {
                    throw new IllegalStateException("no event up from " + c6557oN0.a);
                }
                c6557oN0.a(interfaceC6289nN0, enumC3077bN0);
                arrayList.remove(arrayList.size() - 1);
                enumC3344cN0B = b(interfaceC6021mN0);
            }
            if (i2 == 0) {
                h();
            }
            this.f--;
        }
    }

    public final EnumC3344cN0 b(InterfaceC6021mN0 interfaceC6021mN0) {
        C6557oN0 c6557oN0;
        HashMap map = this.c.S;
        AX1 ax1 = map.containsKey(interfaceC6021mN0) ? ((AX1) map.get(interfaceC6021mN0)).R : null;
        EnumC3344cN0 enumC3344cN0 = (ax1 == null || (c6557oN0 = (C6557oN0) ax1.P) == null) ? null : c6557oN0.a;
        ArrayList arrayList = this.i;
        EnumC3344cN0 enumC3344cN1 = arrayList.isEmpty() ^ true ? (EnumC3344cN0) AbstractC1329Mu.d(arrayList, 1) : null;
        EnumC3344cN0 enumC3344cN2 = this.d;
        if (enumC3344cN0 == null || enumC3344cN0.compareTo(enumC3344cN2) >= 0) {
            enumC3344cN0 = enumC3344cN2;
        }
        return (enumC3344cN1 == null || enumC3344cN1.compareTo(enumC3344cN0) >= 0) ? enumC3344cN0 : enumC3344cN1;
    }

    public final void c(String str) {
        if (this.b) {
            C6380ni.d().b.getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(AbstractC6079mb1.e("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    public final void d(EnumC3077bN0 enumC3077bN0) {
        c("handleLifecycleEvent");
        e(enumC3077bN0.a());
    }

    public final void e(EnumC3344cN0 enumC3344cN0) {
        EnumC3344cN0 enumC3344cN1 = this.d;
        if (enumC3344cN1 == enumC3344cN0) {
            return;
        }
        EnumC3344cN0 enumC3344cN2 = EnumC3344cN0.P;
        EnumC3344cN0 enumC3344cN3 = EnumC3344cN0.O;
        if (enumC3344cN1 == enumC3344cN2 && enumC3344cN0 == enumC3344cN3) {
            throw new IllegalStateException(("State must be at least CREATED to move to " + enumC3344cN0 + ", but was " + this.d + " in component " + this.e.get()).toString());
        }
        this.d = enumC3344cN0;
        if (this.g || this.f != 0) {
            this.h = true;
            return;
        }
        this.g = true;
        h();
        this.g = false;
        if (this.d == enumC3344cN3) {
            this.c = new C4745hc0();
        }
    }

    public final void f(InterfaceC6021mN0 interfaceC6021mN0) {
        c("removeObserver");
        this.c.e(interfaceC6021mN0);
    }

    public final void g(EnumC3344cN0 enumC3344cN0) {
        c("setCurrentState");
        e(enumC3344cN0);
    }

    public final void h() {
        EnumC3344cN0 enumC3344cN0;
        EnumC3344cN0 enumC3344cN1;
        EnumC3077bN0 enumC3077bN0;
        EnumC3077bN0 enumC3077bN1;
        InterfaceC6289nN0 interfaceC6289nN0 = (InterfaceC6289nN0) this.e.get();
        if (interfaceC6289nN0 == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            C4745hc0 c4745hc0 = this.c;
            if (c4745hc0.R == 0 || ((enumC3344cN0 = ((C6557oN0) c4745hc0.O.P).a) == (enumC3344cN1 = ((C6557oN0) c4745hc0.P.P).a) && this.d == enumC3344cN1)) {
                break;
            }
            this.h = false;
            if (this.d.compareTo(enumC3344cN0) < 0) {
                C4745hc0 c4745hc1 = this.c;
                C9545zX1 c9545zX1 = new C9545zX1(c4745hc1.P, c4745hc1.O, 1);
                c4745hc1.Q.put(c9545zX1, Boolean.FALSE);
                while (c9545zX1.hasNext() && !this.h) {
                    Map.Entry entry = (Map.Entry) c9545zX1.next();
                    InterfaceC6021mN0 interfaceC6021mN0 = (InterfaceC6021mN0) entry.getKey();
                    C6557oN0 c6557oN0 = (C6557oN0) entry.getValue();
                    while (c6557oN0.a.compareTo(this.d) > 0 && !this.h && this.c.S.containsKey(interfaceC6021mN0)) {
                        ZM0 zm0 = EnumC3077bN0.Companion;
                        EnumC3344cN0 enumC3344cN2 = c6557oN0.a;
                        zm0.getClass();
                        int iOrdinal = enumC3344cN2.ordinal();
                        if (iOrdinal == 2) {
                            enumC3077bN1 = EnumC3077bN0.ON_DESTROY;
                        } else if (iOrdinal != 3) {
                            enumC3077bN1 = iOrdinal != 4 ? null : EnumC3077bN0.ON_PAUSE;
                        } else {
                            enumC3077bN1 = EnumC3077bN0.ON_STOP;
                        }
                        if (enumC3077bN1 == null) {
                            throw new IllegalStateException("no event down from " + c6557oN0.a);
                        }
                        this.i.add(enumC3077bN1.a());
                        c6557oN0.a(interfaceC6289nN0, enumC3077bN1);
                        NK.k(this.i, 1);
                    }
                }
            }
            AX1 ax1 = this.c.P;
            if (!this.h && ax1 != null && this.d.compareTo(((C6557oN0) ax1.P).a) > 0) {
                C4745hc0 c4745hc2 = this.c;
                c4745hc2.getClass();
                BX1 bx1 = new BX1(c4745hc2);
                c4745hc2.Q.put(bx1, Boolean.FALSE);
                while (bx1.hasNext() && !this.h) {
                    Map.Entry entry2 = (Map.Entry) bx1.next();
                    InterfaceC6021mN0 interfaceC6021mN1 = (InterfaceC6021mN0) entry2.getKey();
                    C6557oN0 c6557oN1 = (C6557oN0) entry2.getValue();
                    while (c6557oN1.a.compareTo(this.d) < 0 && !this.h && this.c.S.containsKey(interfaceC6021mN1)) {
                        this.i.add(c6557oN1.a);
                        ZM0 zm1 = EnumC3077bN0.Companion;
                        EnumC3344cN0 enumC3344cN3 = c6557oN1.a;
                        zm1.getClass();
                        int iOrdinal2 = enumC3344cN3.ordinal();
                        if (iOrdinal2 == 1) {
                            enumC3077bN0 = EnumC3077bN0.ON_CREATE;
                        } else if (iOrdinal2 != 2) {
                            enumC3077bN0 = iOrdinal2 != 3 ? null : EnumC3077bN0.ON_RESUME;
                        } else {
                            enumC3077bN0 = EnumC3077bN0.ON_START;
                        }
                        if (enumC3077bN0 == null) {
                            throw new IllegalStateException("no event up from " + c6557oN1.a);
                        }
                        c6557oN1.a(interfaceC6289nN0, enumC3077bN0);
                        NK.k(this.i, 1);
                    }
                }
            }
        }
        this.h = false;
        this.j.i(this.d);
    }
}
