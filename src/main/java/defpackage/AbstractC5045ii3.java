package defpackage;

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: ii3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5045ii3 {
    public static int a = 3;

    public static boolean a(int i, String str) {
        return a <= i || Log.isLoggable(str, i);
    }

    public static boolean b(Y82 y82, InterfaceC0139Bi0 interfaceC0139Bi0) {
        List list = y82.d;
        if (!y82.f) {
            if ((list instanceof Collection) && list.isEmpty()) {
                return true;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!((Boolean) interfaceC0139Bi0.k(it.next())).booleanValue()) {
                }
            }
            return true;
        }
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (((Boolean) interfaceC0139Bi0.k(it2.next())).booleanValue()) {
                    return true;
                }
            }
        }
        return false;
    }
}
