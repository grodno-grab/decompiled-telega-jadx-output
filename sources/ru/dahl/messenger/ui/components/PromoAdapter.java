package ru.dahl.messenger.ui.components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.LayoutHelper;
import ru.dahl.messenger.data.entity.Position;
import ru.dahl.messenger.data.entity.PromoData;
import ru.dahl.messenger.ui.cells.DahlBannerCell;
import ru.dahl.messenger.ui.components.PromoAdapter;

/* JADX INFO: compiled from: PromoAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class PromoAdapter extends RecyclerView.Adapter {
    private final Position.Type adType;
    private final List<Pair> adsList;
    private final Function0 onDismiss;
    private final BaseFragment parentFragment;

    public final List<Pair> getAdsList() {
        return this.adsList;
    }

    public final Position.Type getAdType() {
        return this.adType;
    }

    public final Function0 getOnDismiss() {
        return this.onDismiss;
    }

    public final BaseFragment getParentFragment() {
        return this.parentFragment;
    }

    public PromoAdapter(List<Pair> adsList, Position.Type adType, Function0 function0, BaseFragment parentFragment) {
        Intrinsics.checkNotNullParameter(adsList, "adsList");
        Intrinsics.checkNotNullParameter(adType, "adType");
        Intrinsics.checkNotNullParameter(parentFragment, "parentFragment");
        this.adsList = adsList;
        this.adType = adType;
        this.onDismiss = function0;
        this.parentFragment = parentFragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public PageViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DahlBannerCell dahlBannerCell = new DahlBannerCell(context, parent, false, this.adType, this.parentFragment);
        dahlBannerCell.setLayoutParams(LayoutHelper.createFrame(-1, -1, 119));
        dahlBannerCell.updateColors();
        dahlBannerCell.setCompact(false, false);
        return new PageViewHolder(dahlBannerCell, this.onDismiss);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(PageViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Pair pair = this.adsList.get(i);
        holder.bind((String) pair.getFirst(), (PromoData) pair.getSecond());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.adsList.size();
    }

    /* JADX INFO: compiled from: PromoAdapter.kt */
    public static final class PageViewHolder extends RecyclerView.ViewHolder {
        private final Function0 onDismiss;
        private final DahlBannerCell view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PageViewHolder(DahlBannerCell view, Function0 function0) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.view = view;
            this.onDismiss = function0;
        }

        public final Function0 getOnDismiss() {
            return this.onDismiss;
        }

        public final DahlBannerCell getView() {
            return this.view;
        }

        public final void bind(final String promoId, final PromoData promoData) {
            Intrinsics.checkNotNullParameter(promoId, "promoId");
            Intrinsics.checkNotNullParameter(promoData, "promoData");
            this.view.configureBanner(promoId, promoData, true);
            this.view.setOnCloseListener(new View.OnClickListener() { // from class: ru.dahl.messenger.ui.components.PromoAdapter$PageViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PromoAdapter.PageViewHolder.bind$lambda$0(this.f$0, promoId, promoData, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(PageViewHolder pageViewHolder, String str, PromoData promoData, View view) {
            pageViewHolder.view.dismissBanner(str, promoData.getPosition().getType());
            Function0 function0 = pageViewHolder.onDismiss;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }
}
