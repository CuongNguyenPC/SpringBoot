import React from "react";
import { BsDash, BsPlus } from "react-icons/bs";


const QuantityUpdater = ({disable, quantity, onIncrease, onDecrease}) => {

  return (
    <section style={{ width: "150px" }}>
      <div className='input-group'>
        <button
          onClick={onDecrease}
          className='btn btn-outline-secondary' disabled={disable}>
          {" "}
          <BsDash />
        </button>

        <input
          name='quantity'
          type='number'
          value={quantity}
          readOnly
          disabled={disable}
          className='form-control text-center'></input>

        <button
          onClick={onIncrease}
          className='btn btn-outline-secondary' disabled={disable}>
          {" "}
          <BsPlus />
        </button>
      </div>
    </section>
  );
};

export default QuantityUpdater;
