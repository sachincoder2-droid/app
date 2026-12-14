package defpackage;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: jp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5337jp implements InterfaceC4174fU, YU, Serializable {
    public final InterfaceC4174fU O;

    public AbstractC5337jp(InterfaceC4174fU interfaceC4174fU) {
        this.O = interfaceC4174fU;
    }

    @Override // defpackage.YU
    public YU e() {
        InterfaceC4174fU interfaceC4174fU = this.O;
        if (interfaceC4174fU instanceof YU) {
            return (YU) interfaceC4174fU;
        }
        return null;
    }

    @Override // defpackage.InterfaceC4174fU
    public final void l(Object obj) {
        InterfaceC4174fU interfaceC4174fU = this;
        while (true) {
            AbstractC5337jp abstractC5337jp = (AbstractC5337jp) interfaceC4174fU;
            InterfaceC4174fU interfaceC4174fU2 = abstractC5337jp.O;
            try {
                obj = abstractC5337jp.u(obj);
                if (obj == XU.O) {
                    return;
                }
            } catch (Throwable th) {
                obj = new NU1(th);
            }
            abstractC5337jp.w();
            if (!(interfaceC4174fU2 instanceof AbstractC5337jp)) {
                interfaceC4174fU2.l(obj);
                return;
            }
            interfaceC4174fU = interfaceC4174fU2;
        }
    }

    public InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public StackTraceElement s() {
        int iIntValue;
        String strC;
        VW vw = (VW) getClass().getAnnotation(VW.class);
        String str = null;
        if (vw == null) {
            return null;
        }
        int iV = vw.v();
        if (iV > 1) {
            throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + iV + ". Please update the Kotlin standard library.").toString());
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            iIntValue = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            iIntValue = -1;
        }
        int i = iIntValue >= 0 ? vw.l()[iIntValue] : -1;
        C6804pI c6804pI = AbstractC5143j53.b;
        C6804pI c6804pI2 = AbstractC5143j53.a;
        if (c6804pI == null) {
            try {
                C6804pI c6804pI3 = new C6804pI(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                AbstractC5143j53.b = c6804pI3;
                c6804pI = c6804pI3;
            } catch (Exception unused2) {
                AbstractC5143j53.b = c6804pI2;
                c6804pI = c6804pI2;
            }
        }
        if (c6804pI != c6804pI2) {
            Method method = c6804pI.a;
            Object objInvoke = method != null ? method.invoke(getClass(), null) : null;
            if (objInvoke != null) {
                Method method2 = c6804pI.b;
                Object objInvoke2 = method2 != null ? method2.invoke(objInvoke, null) : null;
                if (objInvoke2 != null) {
                    Method method3 = c6804pI.c;
                    Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
                    if (objInvoke3 instanceof String) {
                        str = (String) objInvoke3;
                    }
                }
            }
        }
        if (str == null) {
            strC = vw.c();
        } else {
            strC = str + '/' + vw.c();
        }
        return new StackTraceElement(strC, vw.m(), vw.f(), i);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object objS = s();
        if (objS == null) {
            objS = getClass().getName();
        }
        sb.append(objS);
        return sb.toString();
    }

    public abstract Object u(Object obj);

    public void w() {
    }
}
