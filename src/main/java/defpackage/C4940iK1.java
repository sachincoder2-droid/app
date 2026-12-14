package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: iK1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4940iK1 extends AbstractC0979Jk0 {
    private static final C4940iK1 DEFAULT_INSTANCE;
    private static volatile InterfaceC0204By1 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private InterfaceC6781pC0 strings_ = BM1.R;

    static {
        C4940iK1 c4940iK1 = new C4940iK1();
        DEFAULT_INSTANCE = c4940iK1;
        AbstractC0979Jk0.m(C4940iK1.class, c4940iK1);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void o(C4940iK1 c4940iK1, Iterable iterable) {
        InterfaceC6781pC0 interfaceC6781pC0 = c4940iK1.strings_;
        if (!((AbstractC6186n0) interfaceC6781pC0).O) {
            int size = interfaceC6781pC0.size();
            c4940iK1.strings_ = interfaceC6781pC0.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
        }
        List list = c4940iK1.strings_;
        Charset charset = AbstractC7049qC0.a;
        iterable.getClass();
        if (iterable instanceof HK0) {
            List underlyingElements = ((HK0) iterable).getUnderlyingElements();
            HK0 hk0 = (HK0) list;
            int size2 = list.size();
            for (Object obj : underlyingElements) {
                if (obj == null) {
                    String str = "Element at index " + (hk0.size() - size2) + " is null.";
                    for (int size3 = hk0.size() - 1; size3 >= size2; size3--) {
                        hk0.remove(size3);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof C1745Qu) {
                    hk0.c((C1745Qu) obj);
                } else {
                    hk0.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof InterfaceC3070bL1) {
            list.addAll((Collection) iterable);
            return;
        }
        if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) list).ensureCapacity(((Collection) iterable).size() + list.size());
        }
        int size4 = list.size();
        for (Object obj2 : iterable) {
            if (obj2 == null) {
                String str2 = "Element at index " + (list.size() - size4) + " is null.";
                for (int size5 = list.size() - 1; size5 >= size4; size5--) {
                    list.remove(size5);
                }
                throw new NullPointerException(str2);
            }
            list.add(obj2);
        }
    }

    public static C4940iK1 p() {
        return DEFAULT_INSTANCE;
    }

    public static C4672hK1 r() {
        return (C4672hK1) ((AbstractC0771Hk0) DEFAULT_INSTANCE.f(5));
    }

    @Override // defpackage.AbstractC0979Jk0
    public final Object f(int i) {
        switch (AbstractC0094Ax.C(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new TN1(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new C4940iK1();
            case 4:
                return new C4672hK1(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0204By1 c0875Ik0 = PARSER;
                if (c0875Ik0 == null) {
                    synchronized (C4940iK1.class) {
                        try {
                            c0875Ik0 = PARSER;
                            if (c0875Ik0 == null) {
                                c0875Ik0 = new C0875Ik0();
                                PARSER = c0875Ik0;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                return c0875Ik0;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final InterfaceC6781pC0 q() {
        return this.strings_;
    }
}
