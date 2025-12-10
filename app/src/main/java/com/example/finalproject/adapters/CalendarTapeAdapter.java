package com.example.finalproject.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.example.finalproject.R;
import com.example.finalproject.models.CalendarDay;

import java.util.List;

public class CalendarTapeAdapter extends RecyclerView.Adapter<CalendarTapeAdapter.CalendarViewHolder> {

    private List<CalendarDay> days;
    private OnDayClickListener listener;
    private int selectedDay = -1;
    private int selectedColor;
    private int defaultColor;

    public interface OnDayClickListener {
        void onClick(int day);
    }

    public CalendarTapeAdapter(List<CalendarDay> days, OnDayClickListener listener) {
        this.days = days;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CalendarViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // KEMBALIKAN KE VERSI INFLATE YANG PALING SEDERHANA
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_calendar_tape, parent, false);

        // Ambil warna dari resources
        selectedColor = parent.getContext().getResources().getColor(R.color.tape_default, null);
        defaultColor = parent.getContext().getResources().getColor(R.color.paper_cream, null);

        return new CalendarViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CalendarViewHolder holder, int position) {
        CalendarDay day = days.get(position);

        if (!day.isValid) {
            holder.itemView.setVisibility(View.INVISIBLE);
            return;
        } else {
            holder.itemView.setVisibility(View.VISIBLE);
        }

        holder.tvDayNumber.setText(String.valueOf(day.day));

        // Highlight tanggal terpilih
        if (day.day == selectedDay) {
            holder.card.setCardBackgroundColor(selectedColor);
        } else {
            holder.card.setCardBackgroundColor(defaultColor);
        }

        holder.itemView.setOnClickListener(v -> {
            int oldSelectedDay = selectedDay;
            selectedDay = day.day;

            // Optimasi: Hanya update item yang berubah
            if(findPositionByDay(oldSelectedDay) != -1) {
                notifyItemChanged(findPositionByDay(oldSelectedDay));
            }
            notifyItemChanged(position);

            listener.onClick(day.day);
        });
    }

    @Override
    public int getItemCount() {
        return days.size();
    }

    private int findPositionByDay(int dayValue) {
        for (int i = 0; i < days.size(); i++) {
            if (days.get(i).day == dayValue) {
                return i;
            }
        }
        return -1;
    }

    // KEMBALIKAN KE VIEWHOLDER YANG PALING SEDERHANA
    public static class CalendarViewHolder extends RecyclerView.ViewHolder {
        TextView tvDayNumber;
        CardView card;

        public CalendarViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDayNumber = itemView.findViewById(R.id.tvDayNumber);
            // itemView adalah CardView itu sendiri.
            card = (CardView) itemView;
        }
    }
}
