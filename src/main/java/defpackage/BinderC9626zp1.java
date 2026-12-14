package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: zp1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC9626zp1 extends CY2 implements InterfaceC2270Vv0 {
    public final Object b;

    public BinderC9626zp1(Object obj) {
        super("com.google.android.gms.dynamic.IObjectWrapper", 1);
        this.b = obj;
    }

    public static InterfaceC2270Vv0 h(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
        return iInterfaceQueryLocalInterface instanceof InterfaceC2270Vv0 ? (InterfaceC2270Vv0) iInterfaceQueryLocalInterface : new M03(iBinder, "com.google.android.gms.dynamic.IObjectWrapper", 1);
    }

    public static Object i(InterfaceC2270Vv0 interfaceC2270Vv0) {
        if (interfaceC2270Vv0 instanceof BinderC9626zp1) {
            return ((BinderC9626zp1) interfaceC2270Vv0).b;
        }
        IBinder iBinderAsBinder = interfaceC2270Vv0.asBinder();
        Field[] declaredFields = iBinderAsBinder.getClass().getDeclaredFields();
        Field field = null;
        int i = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i++;
                field = field2;
            }
        }
        if (i != 1) {
            throw new IllegalArgumentException(AbstractC6494o8.j("Unexpected number of IObjectWrapper declared fields: ", declaredFields.length));
        }
        Je3.h(field);
        if (field.isAccessible()) {
            throw new IllegalArgumentException("IObjectWrapper declared field not private!");
        }
        field.setAccessible(true);
        try {
            return field.get(iBinderAsBinder);
        } catch (IllegalAccessException e) {
            throw new IllegalArgumentException("Could not access the field in remoteBinder.", e);
        } catch (NullPointerException e2) {
            throw new IllegalArgumentException("Binder object is null.", e2);
        }
    }
}
