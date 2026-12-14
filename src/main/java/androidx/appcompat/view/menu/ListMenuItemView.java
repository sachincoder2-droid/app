package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.getmaya.android.R;
import defpackage.C2231Vl1;
import defpackage.EL2;
import defpackage.InterfaceC0128Bf1;
import defpackage.JN1;
import defpackage.MenuC3957ef1;
import defpackage.MenuItemC5295jf1;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements InterfaceC0128Bf1, AbsListView.SelectionBoundsAdjuster {
    public MenuItemC5295jf1 O;
    public ImageView P;
    public RadioButton Q;
    public TextView R;
    public CheckBox S;
    public TextView T;
    public ImageView U;
    public ImageView V;
    public LinearLayout W;
    public final Drawable a0;
    public final int b0;
    public final Context c0;
    public boolean d0;
    public final Drawable e0;
    public final boolean f0;
    public LayoutInflater g0;
    public boolean h0;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C2231Vl1 c2231Vl1R = C2231Vl1.r(getContext(), attributeSet, JN1.n, R.attr.listMenuViewStyle, 0);
        this.a0 = c2231Vl1R.k(5);
        TypedArray typedArray = (TypedArray) c2231Vl1R.Q;
        this.b0 = typedArray.getResourceId(1, -1);
        this.d0 = typedArray.getBoolean(7, false);
        this.c0 = context;
        this.e0 = c2231Vl1R.k(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.f0 = typedArrayObtainStyledAttributes.hasValue(0);
        c2231Vl1R.v();
        typedArrayObtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.g0 == null) {
            this.g0 = LayoutInflater.from(getContext());
        }
        return this.g0;
    }

    private void setSubMenuArrowVisible(boolean z) {
        ImageView imageView = this.U;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    /* JADX WARN: Code duplicated, block: B:25:0x005a  */
    /* JADX WARN: Code duplicated, block: B:28:0x005e  */
    @Override // defpackage.InterfaceC0128Bf1
    public final void a(MenuItemC5295jf1 menuItemC5295jf1) {
        boolean z;
        int i;
        String string;
        boolean z2;
        this.O = menuItemC5295jf1;
        setVisibility(menuItemC5295jf1.isVisible() ? 0 : 8);
        setTitle(menuItemC5295jf1.e);
        setCheckable(menuItemC5295jf1.isCheckable());
        if (menuItemC5295jf1.n.n()) {
            if ((menuItemC5295jf1.n.m() ? menuItemC5295jf1.j : menuItemC5295jf1.h) != 0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        menuItemC5295jf1.n.m();
        if (z) {
            MenuItemC5295jf1 menuItemC5295jf2 = this.O;
            if (menuItemC5295jf2.n.n()) {
                if ((menuItemC5295jf2.n.m() ? menuItemC5295jf2.j : menuItemC5295jf2.h) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            i = z2 ? 0 : 8;
        }
        if (i == 0) {
            TextView textView = this.T;
            MenuItemC5295jf1 menuItemC5295jf3 = this.O;
            char c = menuItemC5295jf3.n.m() ? menuItemC5295jf3.j : menuItemC5295jf3.h;
            if (c == 0) {
                string = "";
            } else {
                MenuC3957ef1 menuC3957ef1 = menuItemC5295jf3.n;
                Resources resources = menuC3957ef1.a.getResources();
                StringBuilder sb = new StringBuilder();
                if (ViewConfiguration.get(menuC3957ef1.a).hasPermanentMenuKey()) {
                    sb.append(resources.getString(R.string.abc_prepend_shortcut_label));
                }
                int i2 = menuC3957ef1.m() ? menuItemC5295jf3.k : menuItemC5295jf3.i;
                MenuItemC5295jf1.a(i2, 65536, resources.getString(R.string.abc_menu_meta_shortcut_label), sb);
                MenuItemC5295jf1.a(i2, 4096, resources.getString(R.string.abc_menu_ctrl_shortcut_label), sb);
                MenuItemC5295jf1.a(i2, 2, resources.getString(R.string.abc_menu_alt_shortcut_label), sb);
                MenuItemC5295jf1.a(i2, 1, resources.getString(R.string.abc_menu_shift_shortcut_label), sb);
                MenuItemC5295jf1.a(i2, 4, resources.getString(R.string.abc_menu_sym_shortcut_label), sb);
                MenuItemC5295jf1.a(i2, 8, resources.getString(R.string.abc_menu_function_shortcut_label), sb);
                if (c == '\b') {
                    sb.append(resources.getString(R.string.abc_menu_delete_shortcut_label));
                } else if (c == '\n') {
                    sb.append(resources.getString(R.string.abc_menu_enter_shortcut_label));
                } else if (c != ' ') {
                    sb.append(c);
                } else {
                    sb.append(resources.getString(R.string.abc_menu_space_shortcut_label));
                }
                string = sb.toString();
            }
            textView.setText(string);
        }
        if (this.T.getVisibility() != i) {
            this.T.setVisibility(i);
        }
        setIcon(menuItemC5295jf1.getIcon());
        setEnabled(menuItemC5295jf1.isEnabled());
        setSubMenuArrowVisible(menuItemC5295jf1.hasSubMenu());
        setContentDescription(menuItemC5295jf1.q);
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.V;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.V.getLayoutParams();
        rect.top = this.V.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    @Override // defpackage.InterfaceC0128Bf1
    public MenuItemC5295jf1 getItemData() {
        return this.O;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        Field field = EL2.a;
        setBackground(this.a0);
        TextView textView = (TextView) findViewById(R.id.title);
        this.R = textView;
        int i = this.b0;
        if (i != -1) {
            textView.setTextAppearance(this.c0, i);
        }
        this.T = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.U = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.e0);
        }
        this.V = (ImageView) findViewById(R.id.group_divider);
        this.W = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.P != null && this.d0) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.P.getLayoutParams();
            int i3 = layoutParams.height;
            if (i3 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i3;
            }
        }
        super.onMeasure(i, i2);
    }

    public void setCheckable(boolean z) {
        CompoundButton compoundButton;
        View view;
        if (!z && this.Q == null && this.S == null) {
            return;
        }
        if ((this.O.x & 4) != 0) {
            if (this.Q == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.Q = radioButton;
                LinearLayout linearLayout = this.W;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.Q;
            view = this.S;
        } else {
            if (this.S == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.S = checkBox;
                LinearLayout linearLayout2 = this.W;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.S;
            view = this.Q;
        }
        if (z) {
            compoundButton.setChecked(this.O.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox2 = this.S;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.Q;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z) {
        CompoundButton compoundButton;
        if ((this.O.x & 4) != 0) {
            if (this.Q == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.Q = radioButton;
                LinearLayout linearLayout = this.W;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.Q;
        } else {
            if (this.S == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.S = checkBox;
                LinearLayout linearLayout2 = this.W;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.S;
        }
        compoundButton.setChecked(z);
    }

    public void setForceShowIcon(boolean z) {
        this.h0 = z;
        this.d0 = z;
    }

    public void setGroupDividerEnabled(boolean z) {
        ImageView imageView = this.V;
        if (imageView != null) {
            imageView.setVisibility((this.f0 || !z) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        this.O.n.getClass();
        boolean z = this.h0;
        if (z || this.d0) {
            ImageView imageView = this.P;
            if (imageView == null && drawable == null && !this.d0) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.P = imageView2;
                LinearLayout linearLayout = this.W;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.d0) {
                this.P.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.P;
            if (!z) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.P.getVisibility() != 0) {
                this.P.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.R.getVisibility() != 8) {
                this.R.setVisibility(8);
            }
        } else {
            this.R.setText(charSequence);
            if (this.R.getVisibility() != 0) {
                this.R.setVisibility(0);
            }
        }
    }
}
