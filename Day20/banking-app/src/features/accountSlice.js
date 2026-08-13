import { createSlice } from "@reduxjs/toolkit";

const initialState = {
    balance: 5000
};

const accountSlice = createSlice({
    name: "account",

    initialState,

    reducers: {

        credit: (state, action) => {
            state.balance += action.payload;
        },

        debit: (state, action) => {
            if (state.balance >= action.payload) {
                state.balance -= action.payload;
            }
        }
    }
});

export const { credit, debit } = accountSlice.actions;

export default accountSlice.reducer;