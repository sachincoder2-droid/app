package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import com.getmaya.android.R;

/* JADX INFO: renamed from: lf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5829lf {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static C5829lf c;
    public C7389rU1 a;

    public static synchronized void b() {
        if (c == null) {
            C5829lf c5829lf = new C5829lf();
            c = c5829lf;
            c5829lf.a = C7389rU1.c();
            C7389rU1 c7389rU1 = c.a;
            C4561gv1 c4561gv1 = new C4561gv1();
            c4561gv1.a = new int[]{R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};
            c4561gv1.b = new int[]{R.drawable.abc_ic_commit_search_api_mtrl_alpha, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
            c4561gv1.c = new int[]{R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, R.drawable.abc_cab_background_top_mtrl_alpha, R.drawable.abc_text_cursor_material, R.drawable.abc_text_select_handle_left_mtrl, R.drawable.abc_text_select_handle_middle_mtrl, R.drawable.abc_text_select_handle_right_mtrl};
            c4561gv1.d = new int[]{R.drawable.abc_popup_background_mtrl_mult, R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};
            c4561gv1.e = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
            c4561gv1.f = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
            synchronized (c7389rU1) {
                c7389rU1.e = c4561gv1;
            }
        }
    }

    public static void c(Drawable drawable, XQ xq, int[] iArr) {
        PorterDuff.Mode mode = C7389rU1.f;
        int[] state = drawable.getState();
        int[] iArr2 = AbstractC4596h30.a;
        if (drawable.mutate() == drawable) {
            if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
                drawable.setState(new int[0]);
                drawable.setState(state);
            }
            boolean z = xq.b;
            if (!z && !xq.a) {
                drawable.clearColorFilter();
                return;
            }
            PorterDuffColorFilter porterDuffColorFilterG = null;
            ColorStateList colorStateList = z ? (ColorStateList) xq.c : null;
            PorterDuff.Mode mode2 = xq.a ? (PorterDuff.Mode) xq.d : C7389rU1.f;
            if (colorStateList != null && mode2 != null) {
                porterDuffColorFilterG = C7389rU1.g(colorStateList.getColorForState(iArr, 0), mode2);
            }
            drawable.setColorFilter(porterDuffColorFilterG);
        }
    }

    public final synchronized Drawable a(Context context, int i) {
        return this.a.e(context, i);
    }
}
