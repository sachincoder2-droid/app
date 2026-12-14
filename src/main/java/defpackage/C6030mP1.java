package defpackage;

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: mP1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6030mP1 implements InterfaceC5485kN0 {
    public final /* synthetic */ int O;
    public final Object P;

    public /* synthetic */ C6030mP1(Object obj, int i) {
        this.O = i;
        this.P = obj;
    }

    @Override // defpackage.InterfaceC5485kN0
    public final void w(InterfaceC6289nN0 interfaceC6289nN0, EnumC3077bN0 enumC3077bN0) {
        switch (this.O) {
            case 0:
                if (enumC3077bN0 != EnumC3077bN0.ON_CREATE) {
                    throw new AssertionError("Next event must be ON_CREATE");
                }
                interfaceC6289nN0.f().f(this);
                YX1 yx1 = (YX1) this.P;
                Bundle bundleA = yx1.b().a("androidx.savedstate.Restarter");
                if (bundleA == null) {
                    return;
                }
                ArrayList<String> stringArrayList = bundleA.getStringArrayList("classes_to_restore");
                if (stringArrayList == null) {
                    throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                }
                for (String str : stringArrayList) {
                    try {
                        Class<? extends U> clsAsSubclass = Class.forName(str, false, C6030mP1.class.getClassLoader()).asSubclass(WX1.class);
                        try {
                            Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            try {
                                if (!(yx1 instanceof InterfaceC4413gM2)) {
                                    throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner".toString());
                                }
                                C4145fM2 c4145fM2E = ((InterfaceC4413gM2) yx1).e();
                                U70 u70B = yx1.b();
                                c4145fM2E.getClass();
                                LinkedHashMap linkedHashMap = c4145fM2E.a;
                                Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                while (it.hasNext()) {
                                    AbstractC7450rh3.a((AbstractC2807aM2) linkedHashMap.get((String) it.next()), u70B, yx1.f());
                                }
                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                    u70B.f();
                                }
                            } catch (Exception e) {
                                throw new RuntimeException(AbstractC1329Mu.h("Failed to instantiate ", str), e);
                            }
                        } catch (NoSuchMethodException e2) {
                            throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                        }
                    } catch (ClassNotFoundException e3) {
                        throw new RuntimeException(AbstractC6079mb1.e("Class ", str, " wasn't found"), e3);
                    }
                }
                return;
            case 1:
                AbstractActivityC9503zN abstractActivityC9503zN = (AbstractActivityC9503zN) this.P;
                if (abstractActivityC9503zN.S == null) {
                    C8431vN c8431vN = (C8431vN) abstractActivityC9503zN.getLastNonConfigurationInstance();
                    if (c8431vN != null) {
                        abstractActivityC9503zN.S = c8431vN.a;
                    }
                    if (abstractActivityC9503zN.S == null) {
                        abstractActivityC9503zN.S = new C4145fM2();
                    }
                }
                abstractActivityC9503zN.O.f(this);
                return;
            case 2:
                new HashMap();
                InterfaceC0563Fk0[] interfaceC0563Fk0Arr = (InterfaceC0563Fk0[]) this.P;
                if (interfaceC0563Fk0Arr.length > 0) {
                    InterfaceC0563Fk0 interfaceC0563Fk0 = interfaceC0563Fk0Arr[0];
                    throw null;
                }
                if (interfaceC0563Fk0Arr.length <= 0) {
                    return;
                }
                InterfaceC0563Fk0 interfaceC0563Fk1 = interfaceC0563Fk0Arr[0];
                throw null;
            default:
                if (enumC3077bN0 != EnumC3077bN0.ON_CREATE) {
                    throw new IllegalStateException(("Next event must be ON_CREATE, it was " + enumC3077bN0).toString());
                }
                interfaceC6289nN0.f().f(this);
                ((UX1) this.P).b();
                return;
        }
    }
}
