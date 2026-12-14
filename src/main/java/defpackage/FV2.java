package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import com.getmaya.android.R;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class FV2 {
    public static final LinkedHashMap a = new LinkedHashMap();

    public static final InterfaceC2336Wl2 a(Context context) {
        InterfaceC2336Wl2 interfaceC2336Wl2;
        LinkedHashMap linkedHashMap = a;
        synchronized (linkedHashMap) {
            try {
                Object objH = linkedHashMap.get(context);
                if (objH == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    C2053Tt c2053TtA = Og3.a(-1, 0, 6);
                    C0539Fe0 c0539Fe0 = new C0539Fe0(new EV2(contentResolver, uriFor, new KV(c2053TtA, Ub3.d(Looper.getMainLooper())), c2053TtA, context, null), 1);
                    C7747so2 c7747so2B = F63.b();
                    AX ax = AbstractC5651l00.a;
                    objH = AbstractC7301r83.h(c0539Fe0, new C3639dU(AbstractC1743Qt1.b(c7747so2B, AbstractC8996xU0.a)), new C2024Tl2(0L, Long.MAX_VALUE), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                    linkedHashMap.put(context, objH);
                }
                interfaceC2336Wl2 = (InterfaceC2336Wl2) objH;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC2336Wl2;
    }

    public static final AbstractC8175uQ b(View view) {
        Object tag = view.getTag(R.id.androidx_compose_ui_view_composition_context);
        if (tag instanceof AbstractC8175uQ) {
            return (AbstractC8175uQ) tag;
        }
        return null;
    }
}
