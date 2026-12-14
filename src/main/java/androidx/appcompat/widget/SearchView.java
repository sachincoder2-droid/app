package androidx.appcompat.widget;

import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import defpackage.AbstractC5293jf;
import defpackage.C2231Vl1;
import defpackage.C3522d22;
import defpackage.C3789e22;
import defpackage.C4687hO0;
import defpackage.C6804pI;
import defpackage.EL2;
import defpackage.GN0;
import defpackage.InterfaceC2719a22;
import defpackage.InterfaceC2987b22;
import defpackage.InterfaceC3254c22;
import defpackage.InterfaceC6016mM;
import defpackage.JN1;
import defpackage.MV;
import defpackage.NC2;
import defpackage.U12;
import defpackage.V12;
import defpackage.ViewOnClickListenerC7479ro2;
import defpackage.W12;
import defpackage.X12;
import defpackage.Y12;
import defpackage.Z12;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class SearchView extends GN0 implements InterfaceC6016mM {
    public static final C6804pI U0;
    public final CharSequence A0;
    public View.OnFocusChangeListener B0;
    public View.OnClickListener C0;
    public boolean D0;
    public boolean E0;
    public MV F0;
    public boolean G0;
    public CharSequence H0;
    public boolean I0;
    public boolean J0;
    public int K0;
    public boolean L0;
    public CharSequence M0;
    public boolean N0;
    public int O0;
    public SearchableInfo P0;
    public Bundle Q0;
    public final V12 R0;
    public final V12 S0;
    public final WeakHashMap T0;
    public final SearchAutoComplete g0;
    public final View h0;
    public final View i0;
    public final View j0;
    public final ImageView k0;
    public final ImageView l0;
    public final ImageView m0;
    public final ImageView n0;
    public final View o0;
    public C3789e22 p0;
    public final Rect q0;
    public final Rect r0;
    public final int[] s0;
    public final int[] t0;
    public final ImageView u0;
    public final Drawable v0;
    public final int w0;
    public final int x0;
    public final Intent y0;
    public final Intent z0;

    public static class SearchAutoComplete extends AbstractC5293jf {
        public int S;
        public SearchView T;
        public boolean U;
        public final d V;

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.V = new d(this);
            this.S = getThreshold();
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i = configuration.screenWidthDp;
            int i2 = configuration.screenHeightDp;
            if (i >= 960 && i2 >= 720 && configuration.orientation == 2) {
                return MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
            }
            if (i < 600) {
                return (i < 640 || i2 < 480) ? 160 : 192;
            }
            return 192;
        }

        public final void a() {
            if (Build.VERSION.SDK_INT >= 29) {
                c.b(this, 1);
                if (enoughToFilter()) {
                    showDropDown();
                    return;
                }
                return;
            }
            C6804pI c6804pI = SearchView.U0;
            c6804pI.getClass();
            C6804pI.a();
            Method method = c6804pI.c;
            if (method != null) {
                try {
                    method.invoke(this, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public final boolean enoughToFilter() {
            return this.S <= 0 || super.enoughToFilter();
        }

        @Override // defpackage.AbstractC5293jf, android.widget.TextView, android.view.View
        public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.U) {
                d dVar = this.V;
                removeCallbacks(dVar);
                post(dVar);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        public final void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onFocusChanged(boolean z, int i, Rect rect) {
            super.onFocusChanged(z, i, rect);
            SearchView searchView = this.T;
            searchView.u(searchView.E0);
            searchView.post(searchView.R0);
            if (searchView.g0.hasFocus()) {
                searchView.j();
            }
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final boolean onKeyPreIme(int i, KeyEvent keyEvent) {
            if (i == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.T.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onWindowFocusChanged(boolean z) {
            super.onWindowFocusChanged(z);
            if (z && this.T.hasFocus() && getVisibility() == 0) {
                this.U = true;
                Context context = getContext();
                C6804pI c6804pI = SearchView.U0;
                if (context.getResources().getConfiguration().orientation == 2) {
                    a();
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public final void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        public final void replaceText(CharSequence charSequence) {
        }

        public void setImeVisibility(boolean z) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            d dVar = this.V;
            if (!z) {
                this.U = false;
                removeCallbacks(dVar);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.U = true;
                    return;
                }
                this.U = false;
                removeCallbacks(dVar);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        public void setSearchView(SearchView searchView) {
            this.T = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i) {
            super.setThreshold(i);
            this.S = i;
        }
    }

    static {
        C6804pI c6804pI = null;
        if (Build.VERSION.SDK_INT < 29) {
            C6804pI c6804pI2 = new C6804pI();
            c6804pI2.a = null;
            c6804pI2.b = null;
            c6804pI2.c = null;
            C6804pI.a();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", null);
                c6804pI2.a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", null);
                c6804pI2.b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                c6804pI2.c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
            c6804pI = c6804pI2;
        }
        U0 = c6804pI;
    }

    public SearchView(Context context) {
        this(context, null);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_width);
    }

    private void setQuery(CharSequence charSequence) {
        SearchAutoComplete searchAutoComplete = this.g0;
        searchAutoComplete.setText(charSequence);
        searchAutoComplete.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void clearFocus() {
        this.J0 = true;
        super.clearFocus();
        SearchAutoComplete searchAutoComplete = this.g0;
        searchAutoComplete.clearFocus();
        searchAutoComplete.setImeVisibility(false);
        this.J0 = false;
    }

    public int getImeOptions() {
        return this.g0.getImeOptions();
    }

    public int getInputType() {
        return this.g0.getInputType();
    }

    public int getMaxWidth() {
        return this.K0;
    }

    public CharSequence getQuery() {
        return this.g0.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.H0;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.P0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.A0 : getContext().getText(this.P0.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.x0;
    }

    public int getSuggestionRowLayout() {
        return this.w0;
    }

    public MV getSuggestionsAdapter() {
        return this.F0;
    }

    public final Intent h(String str, Uri uri, String str2, String str3) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.M0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.Q0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        intent.setComponent(this.P0.getSearchActivity());
        return intent;
    }

    public final Intent i(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.Q0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    public final void j() {
        int i = Build.VERSION.SDK_INT;
        SearchAutoComplete searchAutoComplete = this.g0;
        if (i >= 29) {
            c.a(searchAutoComplete);
            return;
        }
        C6804pI c6804pI = U0;
        c6804pI.getClass();
        C6804pI.a();
        Method method = c6804pI.a;
        if (method != null) {
            try {
                method.invoke(searchAutoComplete, null);
            } catch (Exception unused) {
            }
        }
        c6804pI.getClass();
        C6804pI.a();
        Method method2 = c6804pI.b;
        if (method2 != null) {
            try {
                method2.invoke(searchAutoComplete, null);
            } catch (Exception unused2) {
            }
        }
    }

    public final void k() {
        SearchAutoComplete searchAutoComplete = this.g0;
        if (!TextUtils.isEmpty(searchAutoComplete.getText())) {
            searchAutoComplete.setText("");
            searchAutoComplete.requestFocus();
            searchAutoComplete.setImeVisibility(true);
        } else if (this.D0) {
            clearFocus();
            u(true);
        }
    }

    public final void l(int i) {
        String strH;
        Cursor cursor = this.F0.Q;
        if (cursor != null && cursor.moveToPosition(i)) {
            Intent intentH = null;
            try {
                try {
                    int i2 = ViewOnClickListenerC7479ro2.l0;
                    String strH2 = ViewOnClickListenerC7479ro2.h(cursor, cursor.getColumnIndex("suggest_intent_action"));
                    if (strH2 == null) {
                        strH2 = this.P0.getSuggestIntentAction();
                    }
                    if (strH2 == null) {
                        strH2 = "android.intent.action.SEARCH";
                    }
                    String strH3 = ViewOnClickListenerC7479ro2.h(cursor, cursor.getColumnIndex("suggest_intent_data"));
                    if (strH3 == null) {
                        strH3 = this.P0.getSuggestIntentData();
                    }
                    if (strH3 != null && (strH = ViewOnClickListenerC7479ro2.h(cursor, cursor.getColumnIndex("suggest_intent_data_id"))) != null) {
                        strH3 = strH3 + "/" + Uri.encode(strH);
                    }
                    intentH = h(strH2, strH3 == null ? null : Uri.parse(strH3), ViewOnClickListenerC7479ro2.h(cursor, cursor.getColumnIndex("suggest_intent_extra_data")), ViewOnClickListenerC7479ro2.h(cursor, cursor.getColumnIndex("suggest_intent_query")));
                } catch (RuntimeException unused) {
                    cursor.getPosition();
                }
            } catch (RuntimeException unused2) {
            }
            if (intentH != null) {
                try {
                    getContext().startActivity(intentH);
                } catch (RuntimeException unused3) {
                    intentH.toString();
                }
            }
        }
        SearchAutoComplete searchAutoComplete = this.g0;
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    public final void m(int i) {
        Editable text = this.g0.getText();
        Cursor cursor = this.F0.Q;
        if (cursor == null) {
            return;
        }
        if (!cursor.moveToPosition(i)) {
            setQuery(text);
            return;
        }
        String strC = this.F0.c(cursor);
        if (strC != null) {
            setQuery(strC);
        } else {
            setQuery(text);
        }
    }

    public final void n(CharSequence charSequence) {
        setQuery(charSequence);
    }

    public final void o() {
        SearchAutoComplete searchAutoComplete = this.g0;
        Editable text = searchAutoComplete.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        if (this.P0 != null) {
            getContext().startActivity(h("android.intent.action.SEARCH", null, null, text.toString()));
        }
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.R0);
        post(this.S0);
        super.onDetachedFromWindow();
    }

    @Override // defpackage.GN0, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            int[] iArr = this.s0;
            SearchAutoComplete searchAutoComplete = this.g0;
            searchAutoComplete.getLocationInWindow(iArr);
            int[] iArr2 = this.t0;
            getLocationInWindow(iArr2);
            int i5 = iArr[1] - iArr2[1];
            int i6 = iArr[0] - iArr2[0];
            int width = searchAutoComplete.getWidth() + i6;
            int height = searchAutoComplete.getHeight() + i5;
            Rect rect = this.q0;
            rect.set(i6, i5, width, height);
            int i7 = rect.left;
            int i8 = rect.right;
            int i9 = i4 - i2;
            Rect rect2 = this.r0;
            rect2.set(i7, 0, i8, i9);
            C3789e22 c3789e22 = this.p0;
            if (c3789e22 == null) {
                C3789e22 c3789e23 = new C3789e22(rect2, rect, searchAutoComplete);
                this.p0 = c3789e23;
                setTouchDelegate(c3789e23);
            } else {
                c3789e22.b.set(rect2);
                Rect rect3 = c3789e22.d;
                rect3.set(rect2);
                int i10 = -c3789e22.e;
                rect3.inset(i10, i10);
                c3789e22.c.set(rect);
            }
        }
    }

    @Override // defpackage.GN0, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        if (this.E0) {
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            int i4 = this.K0;
            size = i4 > 0 ? Math.min(i4, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.K0;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i3 = this.K0) > 0) {
            size = Math.min(i3, size);
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C3522d22)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C3522d22 c3522d22 = (C3522d22) parcelable;
        super.onRestoreInstanceState(c3522d22.O);
        u(c3522d22.Q);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C3522d22 c3522d22 = new C3522d22(super.onSaveInstanceState());
        c3522d22.Q = this.E0;
        return c3522d22;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        post(this.R0);
    }

    public final void p() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.g0.getText());
        if (!z2 && (!this.D0 || this.N0)) {
            z = false;
        }
        int i = z ? 0 : 8;
        ImageView imageView = this.m0;
        imageView.setVisibility(i);
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            drawable.setState(z2 ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    public final void q() {
        int[] iArr = this.g0.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.i0.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.j0.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void r() {
        CharSequence queryHint = getQueryHint();
        CharSequence charSequence = queryHint;
        if (queryHint == null) {
            charSequence = "";
        }
        boolean z = this.D0;
        SearchAutoComplete searchAutoComplete = this.g0;
        CharSequence charSequence2 = charSequence;
        if (z) {
            Drawable drawable = this.v0;
            charSequence2 = charSequence;
            if (drawable != null) {
                int textSize = (int) (((double) searchAutoComplete.getTextSize()) * 1.25d);
                drawable.setBounds(0, 0, textSize, textSize);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
                spannableStringBuilder.setSpan(new ImageSpan(drawable), 1, 2, 33);
                spannableStringBuilder.append(charSequence);
                charSequence2 = spannableStringBuilder;
            }
        }
        searchAutoComplete.setHint(charSequence2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        if (this.J0 || !isFocusable()) {
            return false;
        }
        if (this.E0) {
            return super.requestFocus(i, rect);
        }
        boolean zRequestFocus = this.g0.requestFocus(i, rect);
        if (zRequestFocus) {
            u(false);
        }
        return zRequestFocus;
    }

    public final void s() {
        this.j0.setVisibility(((this.G0 || this.L0) && !this.E0 && (this.l0.getVisibility() == 0 || this.n0.getVisibility() == 0)) ? 0 : 8);
    }

    public void setAppSearchData(Bundle bundle) {
        this.Q0 = bundle;
    }

    public void setIconified(boolean z) {
        if (z) {
            k();
            return;
        }
        u(false);
        SearchAutoComplete searchAutoComplete = this.g0;
        searchAutoComplete.requestFocus();
        searchAutoComplete.setImeVisibility(true);
        View.OnClickListener onClickListener = this.C0;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public void setIconifiedByDefault(boolean z) {
        if (this.D0 == z) {
            return;
        }
        this.D0 = z;
        u(z);
        r();
    }

    public void setImeOptions(int i) {
        this.g0.setImeOptions(i);
    }

    public void setInputType(int i) {
        this.g0.setInputType(i);
    }

    public void setMaxWidth(int i) {
        this.K0 = i;
        requestLayout();
    }

    public void setOnCloseListener(InterfaceC2719a22 interfaceC2719a22) {
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.B0 = onFocusChangeListener;
    }

    public void setOnQueryTextListener(InterfaceC2987b22 interfaceC2987b22) {
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.C0 = onClickListener;
    }

    public void setOnSuggestionListener(InterfaceC3254c22 interfaceC3254c22) {
    }

    public void setQueryHint(CharSequence charSequence) {
        this.H0 = charSequence;
        r();
    }

    public void setQueryRefinementEnabled(boolean z) {
        this.I0 = z;
        MV mv = this.F0;
        if (mv instanceof ViewOnClickListenerC7479ro2) {
            ((ViewOnClickListenerC7479ro2) mv).d0 = z ? 2 : 1;
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.P0 = searchableInfo;
        Intent intent = null;
        SearchAutoComplete searchAutoComplete = this.g0;
        if (searchableInfo != null) {
            searchAutoComplete.setThreshold(searchableInfo.getSuggestThreshold());
            searchAutoComplete.setImeOptions(this.P0.getImeOptions());
            int inputType = this.P0.getInputType();
            if ((inputType & 15) == 1) {
                inputType &= -65537;
                if (this.P0.getSuggestAuthority() != null) {
                    inputType |= 589824;
                }
            }
            searchAutoComplete.setInputType(inputType);
            MV mv = this.F0;
            if (mv != null) {
                mv.b(null);
            }
            if (this.P0.getSuggestAuthority() != null) {
                ViewOnClickListenerC7479ro2 viewOnClickListenerC7479ro2 = new ViewOnClickListenerC7479ro2(getContext(), this, this.P0, this.T0);
                this.F0 = viewOnClickListenerC7479ro2;
                searchAutoComplete.setAdapter(viewOnClickListenerC7479ro2);
                ((ViewOnClickListenerC7479ro2) this.F0).d0 = this.I0 ? 2 : 1;
            }
            r();
        }
        SearchableInfo searchableInfo2 = this.P0;
        boolean z = false;
        if (searchableInfo2 != null && searchableInfo2.getVoiceSearchEnabled()) {
            if (this.P0.getVoiceSearchLaunchWebSearch()) {
                intent = this.y0;
            } else if (this.P0.getVoiceSearchLaunchRecognizer()) {
                intent = this.z0;
            }
            if (intent != null) {
                z = getContext().getPackageManager().resolveActivity(intent, 65536) != null;
            }
        }
        this.L0 = z;
        if (z) {
            searchAutoComplete.setPrivateImeOptions("nm");
        }
        u(this.E0);
    }

    public void setSubmitButtonEnabled(boolean z) {
        this.G0 = z;
        u(this.E0);
    }

    public void setSuggestionsAdapter(MV mv) {
        this.F0 = mv;
        this.g0.setAdapter(mv);
    }

    public final void t(boolean z) {
        boolean z2 = this.G0;
        this.l0.setVisibility((!z2 || !(z2 || this.L0) || this.E0 || !hasFocus() || (!z && this.L0)) ? 8 : 0);
    }

    public final void u(boolean z) {
        this.E0 = z;
        int i = 8;
        int i2 = z ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.g0.getText());
        this.k0.setVisibility(i2);
        t(!zIsEmpty);
        this.h0.setVisibility(z ? 8 : 0);
        ImageView imageView = this.u0;
        imageView.setVisibility((imageView.getDrawable() == null || this.D0) ? 8 : 0);
        p();
        if (this.L0 && !this.E0 && zIsEmpty) {
            this.l0.setVisibility(8);
            i = 0;
        }
        this.n0.setVisibility(i);
        s();
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.searchViewStyle);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.q0 = new Rect();
        this.r0 = new Rect();
        this.s0 = new int[2];
        this.t0 = new int[2];
        this.R0 = new V12(this, 0);
        this.S0 = new V12(this, 1);
        this.T0 = new WeakHashMap();
        a aVar = new a(this);
        b bVar = new b(this);
        Y12 y12 = new Y12(this);
        Z12 z12 = new Z12(this);
        C4687hO0 c4687hO0 = new C4687hO0(this, 1);
        U12 u12 = new U12(this);
        int[] iArr = JN1.q;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        C2231Vl1 c2231Vl1 = new C2231Vl1(context, typedArrayObtainStyledAttributes);
        EL2.c(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i);
        LayoutInflater.from(context).inflate(typedArrayObtainStyledAttributes.getResourceId(9, R.layout.abc_search_view), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(R.id.search_src_text);
        this.g0 = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.h0 = findViewById(R.id.search_edit_frame);
        View viewFindViewById = findViewById(R.id.search_plate);
        this.i0 = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.submit_area);
        this.j0 = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(R.id.search_button);
        this.k0 = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.search_go_btn);
        this.l0 = imageView2;
        ImageView imageView3 = (ImageView) findViewById(R.id.search_close_btn);
        this.m0 = imageView3;
        ImageView imageView4 = (ImageView) findViewById(R.id.search_voice_btn);
        this.n0 = imageView4;
        ImageView imageView5 = (ImageView) findViewById(R.id.search_mag_icon);
        this.u0 = imageView5;
        viewFindViewById.setBackground(c2231Vl1.k(10));
        viewFindViewById2.setBackground(c2231Vl1.k(14));
        imageView.setImageDrawable(c2231Vl1.k(13));
        imageView2.setImageDrawable(c2231Vl1.k(7));
        imageView3.setImageDrawable(c2231Vl1.k(4));
        imageView4.setImageDrawable(c2231Vl1.k(16));
        imageView5.setImageDrawable(c2231Vl1.k(13));
        this.v0 = c2231Vl1.k(12);
        NC2.a(imageView, getResources().getString(R.string.abc_searchview_description_search));
        this.w0 = typedArrayObtainStyledAttributes.getResourceId(15, R.layout.abc_search_dropdown_item_icons_2line);
        this.x0 = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        imageView.setOnClickListener(aVar);
        imageView3.setOnClickListener(aVar);
        imageView2.setOnClickListener(aVar);
        imageView4.setOnClickListener(aVar);
        searchAutoComplete.setOnClickListener(aVar);
        searchAutoComplete.addTextChangedListener(u12);
        searchAutoComplete.setOnEditorActionListener(y12);
        searchAutoComplete.setOnItemClickListener(z12);
        searchAutoComplete.setOnItemSelectedListener(c4687hO0);
        searchAutoComplete.setOnKeyListener(bVar);
        searchAutoComplete.setOnFocusChangeListener(new W12(this));
        setIconifiedByDefault(typedArrayObtainStyledAttributes.getBoolean(8, true));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
        if (dimensionPixelSize != -1) {
            setMaxWidth(dimensionPixelSize);
        }
        this.A0 = typedArrayObtainStyledAttributes.getText(6);
        this.H0 = typedArrayObtainStyledAttributes.getText(11);
        int i2 = typedArrayObtainStyledAttributes.getInt(3, -1);
        if (i2 != -1) {
            setImeOptions(i2);
        }
        int i3 = typedArrayObtainStyledAttributes.getInt(2, -1);
        if (i3 != -1) {
            setInputType(i3);
        }
        setFocusable(typedArrayObtainStyledAttributes.getBoolean(0, true));
        c2231Vl1.v();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.y0 = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.z0 = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.o0 = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new X12(this));
        }
        u(this.D0);
        r();
    }
}
