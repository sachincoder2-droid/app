package defpackage;

import android.content.Context;
import android.content.res.Resources;
import com.getmaya.android.R;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class CG2 {
    public final /* synthetic */ int a = 1;
    public final Object b;

    public CG2(Context context) {
        this.b = context;
    }

    public final String a(Object[] objArr, int i) {
        switch (this.a) {
            case 0:
                int length = objArr.length;
                Resources resources = (Resources) this.b;
                return length == 0 ? resources.getString(i) : resources.getString(i, Arrays.copyOf(objArr, objArr.length));
            default:
                return AbstractC8765wc3.h((Context) this.b, i, Arrays.copyOf(objArr, objArr.length));
        }
    }

    public final String b(Object[] objArr, int i) {
        switch (this.a) {
            case 0:
                int length = objArr.length;
                Resources resources = (Resources) this.b;
                return length == 0 ? resources.getQuantityString(R.plurals.settings_voice_free_used, i) : resources.getQuantityString(R.plurals.settings_voice_free_used, i, Arrays.copyOf(objArr, objArr.length));
            default:
                return AbstractC8765wc3.g((Context) this.b, R.plurals.settings_voice_free_used, i, Arrays.copyOf(objArr, objArr.length));
        }
    }

    public CG2(Context context, EnumC8942xG2 enumC8942xG2) {
        Object obj = BG2.a;
        this.b = BG2.b(context, enumC8942xG2).getResources();
    }
}
